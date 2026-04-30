//package com.myFullstackIbrahim.employee_managment.config;
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//
//@Component
/// /“Create an object of this class and manage it as a Bean”
/// /Spring scans packages
/// /   ↓
/// /Finds @Component
/// /   ↓
/// /Creates an instance (object)
/// /   ↓
/// /Stores it in the Spring container
//public class JwtAuthFilter extends OncePerRequestFilter {
//    @Autowired
//    private JwtHelper jwtHelper;
//    @Autowired
//    private UserDetailsService userDetailsService;
//
//    //    Spring will:
////
////    create one instance of JwtAuthFilter
////    manage it automatically
////    allow you to inject it elsewhere
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        String authHeader = request.getHeader("Authorization");
//        String token = null;
//        String header = "Bearer ";
//        if (authHeader != null && authHeader.startsWith(header)) {
//            token = authHeader.substring(header.length());
//        }
//        if (token == null) {
//            filterChain.doFilter(request, response);
//            return;
//
//        }
//        String username = jwtHelper.extractUsername(token);
//        if (username != null) {
//            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
//            Boolean isTokenValid = jwtHelper.isTokenValid(token, userDetails);
//            if (isTokenValid) {
//                var authenticationToken = new UsernamePasswordAuthenticationToken(
//                        userDetails, null, userDetails.getAuthorities()
//                );
//                authenticationToken.setDetails(
//                        new WebAuthenticationDetailsSource().buildDetails(request)
//                );
////                👉 It is a static holder (global access point)
////
////                Think of it like:
////                "Thread-local storage for the current user"
//                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
//
//            }
//        }
//        filterChain.doFilter(request, response);
//    }
//}
