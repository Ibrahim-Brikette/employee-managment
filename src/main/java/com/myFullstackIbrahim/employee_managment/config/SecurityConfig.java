package com.myFullstackIbrahim.employee_managment.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
///
@EnableMethodSecurity
/// /Enables Spring Security for your app
/// /
/// /✔️ It tells Spring:
/// /
/// /activate security filters
/// /apply authentication & authorization rules
/// /
/// /💡 Without it → your security config won’t work
public class SecurityConfig {
    @Autowired
    private UserDetailsService userDetailService;


    //    @Autowired
//    private JwtAuthFilter jwtAuthFilter;
//
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthFilter jwtAuthFilter) throws Exception {
        //public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationManager authenticationManager) throws Exception {
        http.cors(
//                AbstractHttpConfigurer::disable
                        c -> {
                            CorsConfigurationSource source = corsConfigurationSource();
                            c.configurationSource(source);
                        }
                )
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> {
                    auth.requestMatchers(
//                                    "/employees", /*when it comented it is black listed*/
                                    "/auth/signup",
                                    "/auth/login",
                                    "/auth/forgot-password",
                                    "/auth/reset-password",
                                    "/auth/refresh",  // credential is the HttpOnly cookie, not a JWT
                                    "/auth/logout",   // access token may be expired at logout time
                                    // Swagger UI + OpenAPI spec (springdoc)
                                    "/swagger-ui.html",
                                    "/swagger-ui/**",
                                    "/v3/api-docs",
                                    "/v3/api-docs/**"
                            ).permitAll()
//                            🔥 Why it crashes
//
//                                Spring expects every matcher to end with an authorization rule, like:
//
//                                permitAll()
//                                authenticated()
//                                hasRole(...)
//                                denyAll()
//                            ❌ Your situation
//                          requestMatchers("/employees")   ← no rule ❗
                            .requestMatchers("/employees").hasRole("ADMIN")
                            //get all
                            .requestMatchers(HttpMethod.GET, "/employees").hasAnyRole("ADMIN", "USER")//.authenticated();//necessary too
                            //get one
                            .requestMatchers(HttpMethod.GET, "/employees/{employeeId}").hasAnyRole("ADMIN", "USER")
                            //create
                            .requestMatchers(HttpMethod.POST, "/employees/{employeeId}").hasAnyRole("ADMIN", "USER")
                            //delete
                            .requestMatchers(HttpMethod.DELETE, "/employees/{employeeId}").hasRole("ADMIN")
                            // update
                            .requestMatchers(HttpMethod.PUT, "/employees/{employeeId}").hasAnyRole("ADMIN", "USER")
                            // create leave request
                            .requestMatchers(HttpMethod.POST, "/employees/{employeeId}/leave-request").hasAnyRole("ADMIN", "USER")
                            //get all leave requests
                            .requestMatchers(HttpMethod.GET, "/employees/{employeeId}/leave-requests").hasAnyRole("ADMIN", "USER")
                            .requestMatchers(HttpMethod.GET, "/employees/{employeeId}/leave-requests/{leaveId}").hasAnyRole("ADMIN", "USER")
                            .requestMatchers(HttpMethod.PUT, "/employees/{employeeId}/leave-requests/{leaveId}").hasAnyRole("ADMIN", "USER")
                            // account management (admin only — enforced again by @PreAuthorize in the controller)
                            .requestMatchers("/accounts/**").hasRole("ADMIN")

// those two lignes are like anomaly even when the url is not mentionned in the list it gives back data wich is BIZARE
                            .anyRequest()
                            .authenticated()

                    ;
                })
//                .httpBasic(Customizer.withDefaults())//is necessary
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .authenticationManager(authenticationManager(http))
        ;
        return http.build();

    }

    @Bean
    AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        var authBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
        authBuilder.userDetailsService(userDetailService).passwordEncoder(passwordEncoder());
        return authBuilder.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:5173"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;


    }
}
