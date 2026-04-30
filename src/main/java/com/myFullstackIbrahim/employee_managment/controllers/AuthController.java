//package com.myFullstackIbrahim.employee_managment.controllers;
//
//import com.myFullstackIbrahim.employee_managment.dtos.LoginRequest;
//import com.myFullstackIbrahim.employee_managment.dtos.SignupRequest;
//import com.myFullstackIbrahim.employee_managment.services.AuthService;
//import com.myFullstackIbrahim.employee_managment.shared.GlobalResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/auth")
//public class AuthController {
//    @Autowired
//    AuthService userAccountService;
//
//    @PostMapping("/signup")
//    public ResponseEntity<GlobalResponse<String>> signup(@RequestBody SignupRequest userAccount) {
//        userAccountService.createOne(userAccount);
//        return new ResponseEntity<>(new GlobalResponse<>("Account Created "), HttpStatus.CREATED);
//    }
//
//    @PostMapping("/login")
//    public ResponseEntity<GlobalResponse<String>> login(@RequestBody LoginRequest userAccount) {
//        String token = userAccountService.login(userAccount);
//        return new ResponseEntity<>(new GlobalResponse<>(token), HttpStatus.CREATED);
//
//    }
//}
