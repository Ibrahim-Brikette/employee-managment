package com.myFullstackIbrahim.employee_managment.controllers;

import com.myFullstackIbrahim.employee_managment.dtos.*;
import com.myFullstackIbrahim.employee_managment.services.AuthService;
import com.myFullstackIbrahim.employee_managment.shared.GlobalResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.NoSuchAlgorithmException;
import java.time.Duration;

@RestController
@RequestMapping("/auth")
@Tag(name = "Auth", description = "Signup, login, password reset and token refresh (public endpoints)")
@SecurityRequirements // public: no JWT needed
public class AuthController {
    /**
     * Scoped to /auth/refresh so the browser attaches the cookie only to that endpoint
     * and not to every API call.
     */
    static final String REFRESH_COOKIE_PATH = "/auth/refresh";
    @Autowired
    AuthService userAccountService;

//    @PostMapping("/signup")
//    public ResponseEntity<GlobalResponse<String>> signup(@RequestBody SignupRequest userAccount) {
//        userAccountService.createOne(userAccount);
//        return new ResponseEntity<>(new GlobalResponse<>("Account Created "), HttpStatus.CREATED);
//    }

    @Operation(summary = "Create an account", description = "Requires the invitation token sent by email (query param 'token').")
    @PostMapping("/signup")
    public ResponseEntity<GlobalResponse<String>> signup(@RequestBody SignupRequest userAccount, @RequestParam String token) {
        userAccountService.createOne(userAccount, token);
        return new ResponseEntity<>(new GlobalResponse<>("Account Created "), HttpStatus.CREATED);
    }

    @Operation(summary = "Log in", description = "Returns the JWT access token in 'data' and sets the HttpOnly refresh_token cookie. Copy 'data' into the Authorize dialog.")
    @PostMapping("/login")
    public ResponseEntity<GlobalResponse<String>> login(@RequestBody LoginRequest userAccount, HttpServletResponse response) throws NoSuchAlgorithmException {
        LoginResponse tokens = userAccountService.login(userAccount);
        response.addHeader(HttpHeaders.SET_COOKIE, buildRefreshCookie(tokens.getRefreshToken()).toString());
        return new ResponseEntity<>(new GlobalResponse<>(tokens.getAccessToken()), HttpStatus.CREATED);
    }

    @Operation(summary = "Request a password-reset email")
    @PostMapping("/forgot-password")
    public ResponseEntity<GlobalResponse<String>> forgotPassword(@RequestBody ResetPasword user) {
        userAccountService.initiatePasswordReset(user);
        return new ResponseEntity<>(new GlobalResponse<>("Check you email"), HttpStatus.CREATED);

    }

    @Operation(summary = "Reset the password with the emailed token")
    @PostMapping("/reset-password")
    public ResponseEntity<GlobalResponse<String>> resetPassword(@RequestBody ResetPaswordRequest user) {
        userAccountService.resetPassword(user);
        return new ResponseEntity<>(new GlobalResponse<>("Account Created "), HttpStatus.CREATED);
    }

    @Operation(summary = "Get a new access token", description = "Uses the refresh_token cookie set by /auth/login (sent automatically by the browser).")
    @PostMapping("/refresh")
    public ResponseEntity<GlobalResponse<String>> refresh(
            @CookieValue("refresh_token") String rawToken,
            HttpServletResponse response) throws NoSuchAlgorithmException {
        LoginResponse tokens = userAccountService.refresh(rawToken);
        //  ResponseCookie cookie = ResponseCookie.from("refresh_token", tokens.getRefreshToken())
        //          .httpOnly(true)        → Blocks JS from reading via document.cookie (XSS protection)
        //          .secure(false)         → true in prod (HTTPS only)
        //          .path(REFRESH_COOKIE_PATH) → browser only sends cookie to /auth/refresh
        //          .maxAge(Duration.ofDays(7)) → matches expiryAt in RefreshTokenService, resets on rotation
        //          .sameSite("Strict")    → only sent from your own domain (CSRF protection)
        //          .build();
        response.addHeader(HttpHeaders.SET_COOKIE, buildRefreshCookie(tokens.getRefreshToken()).toString());
        return new ResponseEntity<>(new GlobalResponse<>(tokens.getAccessToken()), HttpStatus.OK);
    }

    @Operation(summary = "Log out", description = "Revokes the refresh token from the refresh_token cookie and clears it.")
    @PostMapping("/logout")
    public ResponseEntity<GlobalResponse<String>> logout(
            @CookieValue("refresh_token") String rawToken,
            HttpServletResponse response) throws NoSuchAlgorithmException {
        userAccountService.logout(rawToken);
        response.addHeader(HttpHeaders.SET_COOKIE, clearRefreshCookie().toString());
        return new ResponseEntity<>(new GlobalResponse<>("Logged out successfully"), HttpStatus.OK);
    }

    private ResponseCookie buildRefreshCookie(String rawToken) {
        return ResponseCookie.from("refresh_token", rawToken)
                .httpOnly(true)
                .secure(false)
                .path(REFRESH_COOKIE_PATH)
                .maxAge(Duration.ofDays(7))
                .sameSite("Strict")
                .build();
    }

    private ResponseCookie clearRefreshCookie() {
        return ResponseCookie.from("refresh_token", "")
                .httpOnly(true)
                .secure(false)
                .path(REFRESH_COOKIE_PATH)
                .maxAge(0)
                // Max-Age=0 → browser deletes the cookie immediately
                .sameSite("Strict")
                .build();
    }
}
