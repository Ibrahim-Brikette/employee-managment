package com.myFullstackIbrahim.employee_managment.controllers;

import com.myFullstackIbrahim.employee_managment.dtos.LoginRequest;
import com.myFullstackIbrahim.employee_managment.dtos.ResetPasword;
import com.myFullstackIbrahim.employee_managment.dtos.ResetPaswordRequest;
import com.myFullstackIbrahim.employee_managment.dtos.SignupRequest;
import com.myFullstackIbrahim.employee_managment.services.AuthService;
import com.myFullstackIbrahim.employee_managment.shared.GlobalResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    AuthService userAccountService;

//    @PostMapping("/signup")
//    public ResponseEntity<GlobalResponse<String>> signup(@RequestBody SignupRequest userAccount) {
//        userAccountService.createOne(userAccount);
//        return new ResponseEntity<>(new GlobalResponse<>("Account Created "), HttpStatus.CREATED);
//    }

    @PostMapping("/signup")
    public ResponseEntity<GlobalResponse<String>> signup(@RequestBody SignupRequest userAccount, @RequestParam String token) {
        System.out.println(" the controller token = " + token);
        userAccountService.createOne(userAccount, token);
        return new ResponseEntity<>(new GlobalResponse<>("Account Created "), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<GlobalResponse<String>> login(@RequestBody LoginRequest userAccount) {
        String token = userAccountService.login(userAccount);
        return new ResponseEntity<>(new GlobalResponse<>(token), HttpStatus.CREATED);

    }

    @PostMapping("/forgot-password")
    public ResponseEntity<GlobalResponse<String>> forgotPassword(@RequestBody ResetPasword user) {
        userAccountService.initiatePasswordReset(user);
        return new ResponseEntity<>(new GlobalResponse<>("Check you email"), HttpStatus.CREATED);

    }

    @PostMapping("/reset-password")
    public ResponseEntity<GlobalResponse<String>> resetPassword(@RequestBody ResetPaswordRequest user) {
        userAccountService.resetPassword(user);
        return new ResponseEntity<>(new GlobalResponse<>("Account Created "), HttpStatus.CREATED);
    }
}
