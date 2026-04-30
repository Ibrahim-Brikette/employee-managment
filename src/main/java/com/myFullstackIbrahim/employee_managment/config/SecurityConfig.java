//package com.myFullstackIbrahim.employee_managment.config;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.HttpMethod;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//@Configuration
//@EnableWebSecurity
//@EnableMethodSecurity
/// /Enables Spring Security for your app
/// /
/// /✔️ It tells Spring:
/// /
/// /activate security filters
/// /apply authentication & authorization rules
/// /
/// /💡 Without it → your security config won’t work
//public class SecurityConfig {
//    @Autowired
//    private UserDetailsService userDetailService;
//    @Autowired
//    private JwtAuthFilter jwtAuthFilter;
//
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationManager authenticationManager) throws Exception {
//        http.cors(AbstractHttpConfigurer::disable)
//                .csrf(AbstractHttpConfigurer::disable)
//                .authorizeHttpRequests(auth -> {
//                    auth.requestMatchers(
//                                    "/auth/signup",
//                                    "/auth/login"
//
//                            ).permitAll()
//                            //get all
//                            .requestMatchers(HttpMethod.GET, "/employees").hasAnyRole("ADMIN", "USER")//.authenticated();//necessary too
//                            //get one
//                            .requestMatchers(HttpMethod.GET, "/employees/{employeeId}").hasAnyRole("ADMIN", "USER")
//                            //create
//                            .requestMatchers(HttpMethod.POST, "/employees/{employeeId}").hasAnyRole("ADMIN", "USER")
//                            //delete
//                            .requestMatchers(HttpMethod.DELETE, "/employees/{employeeId}").hasRole("ADMIN")
//                            // update
//                            .requestMatchers(HttpMethod.PUT, "/employees/{employeeId}").hasAnyRole("ADMIN", "USER")
//                            // create leave request
//                            .requestMatchers(HttpMethod.POST, "/employees/{employeeId}/leave-requestes").hasAnyRole("ADMIN", "USER")
//
//                            //get all leave requests
//                            .requestMatchers(HttpMethod.GET, "/employees/{employeeId}/leave-requests").hasAnyRole("ADMIN", "USER")
//                            .requestMatchers(HttpMethod.GET, "/employees/{employeeId}/leave-requests/{leaveId}").hasAnyRole("ADMIN", "USER")
//                            .requestMatchers(HttpMethod.PUT, "/employees/{employeeId}/leave-requestes/{leaveId}").hasAnyRole("ADMIN", "USER")
//                            .anyRequest()
//                            .authenticated()
//
//                    ;
//                })
////                .httpBasic(Customizer.withDefaults())//is necessary
//                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
//                .authenticationManager(authenticationManager(http))
//        ;
//        return http.build();
//
//    }
//
//    @Bean
//    AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
//        var authBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
//        authBuilder.userDetailsService(userDetailService).passwordEncoder(passwordEncoder());
//        return authBuilder.build();
//    }
//}
