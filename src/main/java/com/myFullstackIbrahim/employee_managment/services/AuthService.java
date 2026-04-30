//package com.myFullstackIbrahim.employee_managment.services;
//
//import com.myFullstackIbrahim.employee_managment.abstracts.UserAccountService;
//import com.myFullstackIbrahim.employee_managment.config.JwtHelper;
//import com.myFullstackIbrahim.employee_managment.dtos.LoginRequest;
//import com.myFullstackIbrahim.employee_managment.dtos.SignupRequest;
//import com.myFullstackIbrahim.employee_managment.entities.UserAccount;
//import com.myFullstackIbrahim.employee_managment.repositories.EmployeeRepo;
//import com.myFullstackIbrahim.employee_managment.repositories.UserAccountRepo;
//import com.myFullstackIbrahim.employee_managment.shared.CustomResponseException;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.UUID;
//
//@Service
//public class AuthService implements UserAccountService /*, UserDetailsService*/ {
/// /    The dependencies of some of the beans in the application context form a cycle:
/// /
/// /            ┌─────┐
/// /            |           securityConfig (field private com.myFullstackIbrahim.employee_managment.services.UserAccountServiceImpl com.myFullstackIbrahim.employee_managment.config.SecurityConfig.userAccountService)
/// /            ↑     ↓
/// /                    |  userAccountServiceImpl (field private org.springframework.security.crypto.password.PasswordEncoder com.myFullstackIbrahim.employee_managment.services.UserAccountServiceImpl.passwordEncoder)
/// /            └─────┘
/// /
/// /
/// /    Action:
/// /
/// /    Relying upon circular references is discouraged and they are prohibited by default. Update your application to remove the dependency cycle between beans. As a last resort, it may be possible to break the cycle automatically by setting spring.main.allow-circular-references to true.
//
//
//    @Autowired
//    private UserAccountRepo userAccountRepo;
//    @Autowired
//    private EmployeeRepo employeeRepo;
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//    @Autowired
//    private AuthenticationManager authenticationManager;
//    @Autowired
//    private JwtHelper jwtHelper;
//
//
//    @Override
//    public UserAccount findOne(UUID userId) {
//        return userAccountRepo.findById(userId)
//                .orElseThrow(() -> CustomResponseException.ResourceNotFound("User not found with id: " + userId));
//
//
//    }
//
//    @Override
//    public void createOne(SignupRequest userAccount) {
//        UserAccount user = new UserAccount();
//        user.setUsername(userAccount.username());
//        user.setPassword(passwordEncoder.encode(userAccount.password()));
//        user.setEmployee(employeeRepo.findById(userAccount.employeeId())
//                .orElseThrow(() -> CustomResponseException.ResourceNotFound("Employee not found with id: " + userAccount.employeeId())));
//        userAccountRepo.save(user);
//
//    }
//
//    @Override
//    public UserAccount updateOne(UUID userId, SignupRequest userAccount) {
//        return null;
//    }
//
//
//    @Override
//    public List<UserAccount> findAll() {
//        return userAccountRepo.findAll();
//    }
//
//    @Override
//    public void deleteOne(UUID userId) {
//
//    }
//
//
//    public String login(LoginRequest loginRequest) {
//        authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                        loginRequest.username(),
//                        loginRequest.password()
//                )
//        );
//
//        UserAccount user = userAccountRepo.findByUsername(loginRequest.username()).
//                orElseThrow(() -> CustomResponseException.BadRequest("Please verify the credentials"));
//        Map<String, Object> claims = new HashMap<>();
//        claims.put("userId", user.getId());
//        return jwtHelper.generateToken(claims, user);
//
//    }
//}
////return User.builder()
////        .username(user.getUsername())
////        .password(user.getPassword())
////        .roles(user.getRole())
////        .accountExpired(false)
////        .accountLocked(false)
////        .credentialsExpired(false)
////        .disabled(false)
////        .build();
