//package com.myFullstackIbrahim.employee_managment.utils;
//
//import com.myFullstackIbrahim.employee_managment.repositories.UserAccountRepo;
//import com.myFullstackIbrahim.employee_managment.shared.CustomResponseException;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.stereotype.Component;
//
//import java.util.UUID;
//
//@Component
//public class SecurityUtils {
//    @Autowired
//    private UserAccountRepo userAccountRepo;
//
//    //    in this function we will extract the user
/// /    from the token wich is stored in SecurityContextHolder
/// /    than thanks to userAccountRepo we will verify if the employeeId given in the url
/// /    is the emplyee who is connected and return true or false
//    public boolean isOwner(UUID incomingEmployeeId) {
//        final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        if (authentication == null || !authentication.isAuthenticated())
//            throw CustomResponseException.Forbidden("Access is enabled");
//
//        final UserDetails user = (UserDetails) authentication.getPrincipal();
//
//        return userAccountRepo.isOwner(user.getUsername(), incomingEmployeeId);
//
//    }
//}
