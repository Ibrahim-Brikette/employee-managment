//package com.myFullstackIbrahim.employee_managment.services;
//
//import com.myFullstackIbrahim.employee_managment.entities.UserAccount;
//import com.myFullstackIbrahim.employee_managment.repositories.UserAccountRepo;
//import com.myFullstackIbrahim.employee_managment.shared.CustomResponseException;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//@Service
//public class UserDetailServiceImpl implements UserDetailsService {
//    @Autowired
//    private UserAccountRepo userAccountRepo;
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        UserAccount user = userAccountRepo.findByUsername(username)
//                .orElseThrow(() -> CustomResponseException.BadCredentials("Bad Credentials"));
//
//        return User.builder()
//                .username(user.getUsername())
//                .password(user.getPassword())
//                .roles(user.getRole())
//                .build();
//    }
//}
