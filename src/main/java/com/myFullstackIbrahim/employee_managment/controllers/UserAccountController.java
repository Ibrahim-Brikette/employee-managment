package com.myFullstackIbrahim.employee_managment.controllers;

import com.myFullstackIbrahim.employee_managment.entities.UserAccount;
import com.myFullstackIbrahim.employee_managment.services.AuthService;
import com.myFullstackIbrahim.employee_managment.shared.GlobalResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/accounts")
@Tag(name = "Accounts", description = "User account management (ADMIN only)")
public class UserAccountController {

    @Autowired
    private AuthService authService;

    @Operation(summary = "List user accounts")
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<GlobalResponse<List<UserAccount>>> findAll() {
        return new ResponseEntity<>(new GlobalResponse<>(authService.findAll()), HttpStatus.OK);
    }

    @Operation(summary = "Delete a user account", description = "You cannot delete your own account.")
    @DeleteMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteOne(
            @PathVariable UUID userId,
            @AuthenticationPrincipal UserDetails currentUser
    ) {
        authService.deleteOne(userId, currentUser.getUsername());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @Operation(summary = "Change a user's role", description = "Body example: {\"role\": \"ADMIN\"}")
    @PutMapping("/{userId}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<GlobalResponse<UserAccount>> updateRole(
            @PathVariable UUID userId,
            @RequestBody RoleUpdateRequest body
    ) {
        return new ResponseEntity<>(new GlobalResponse<>(authService.updateRole(userId, body.role())), HttpStatus.OK);
    }

    public record RoleUpdateRequest(String role) {}
}
