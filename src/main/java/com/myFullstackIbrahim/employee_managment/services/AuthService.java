package com.myFullstackIbrahim.employee_managment.services;

//import com.myFullstackIbrahim.employee_managment.abstracts.UserAccountService;
//import com.myFullstackIbrahim.employee_managment.config.JwtHelper;

import com.myFullstackIbrahim.employee_managment.config.JwtHelper;
import com.myFullstackIbrahim.employee_managment.dtos.LoginRequest;
import com.myFullstackIbrahim.employee_managment.dtos.ResetPasword;
import com.myFullstackIbrahim.employee_managment.dtos.ResetPaswordRequest;
import com.myFullstackIbrahim.employee_managment.dtos.SignupRequest;
import com.myFullstackIbrahim.employee_managment.entities.Employee;
import com.myFullstackIbrahim.employee_managment.entities.PasswordResetToken;
import com.myFullstackIbrahim.employee_managment.entities.UserAccount;
import com.myFullstackIbrahim.employee_managment.repositories.EmployeeRepo;
import com.myFullstackIbrahim.employee_managment.repositories.PasswordResetRepo;
import com.myFullstackIbrahim.employee_managment.repositories.UserAccountRepo;
import com.myFullstackIbrahim.employee_managment.shared.CustomResponseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.mail.MailException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class AuthService /*implements UserAccountService , UserDetailsService*/ {
//   The dependencies of some of the beans in the application context form a cycle://
//           ┌─────┐
//           |           securityConfig (field private com.myFullstackIbrahim.employee_managment.services.UserAccountServiceImpl com.myFullstackIbrahim.employee_managment.config.SecurityConfig.userAccountService)
//           ↑     ↓
//                   |  userAccountServiceImpl (field private org.springframework.security.crypto.password.PasswordEncoder com.myFullstackIbrahim.employee_managment.services.UserAccountServiceImpl.passwordEncoder)
//           └─────┘//
//   Action://
//   Relying upon circular references is discouraged and they are prohibited by default. Update your application to remove the dependency cycle between beans. As a last resort, it may be possible to break the cycle automatically by setting spring.main.allow-circular-references to true.


    @Autowired
    private UserAccountRepo userAccountRepo;
    @Autowired
    private EmployeeRepo employeeRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    //@Autowired
    //private AuthenticationManager authenticationManager;
    //@Autowired
    //private JwtHelper jwtHelper;
    @Autowired
    private JwtHelper jwtHelper;
    @Autowired
    private EmailService emailService;
    @Autowired
    private PasswordResetRepo passwordResetRepo;

    public UserAccount findOne(UUID userId) {
        return userAccountRepo.findById(userId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("User not found with id: " + userId));


    }

    public void createOne(SignupRequest userAccount) {
        UserAccount user = new UserAccount();
        user.setUsername(userAccount.username());
        user.setPassword(passwordEncoder.encode(userAccount.password()));
        user.setEmployee(employeeRepo.findById(userAccount.employeeId())
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("Employee not found with id: " + userAccount.employeeId())));
        userAccountRepo.save(user);

    }

    public void createOne(SignupRequest userAccount, String token) {
        System.out.println("token = " + token);
        Employee employee = employeeRepo.findByToken(token.trim())
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("Invalid token!!!! " + token));
        if (employee.isVerified()) {
            throw CustomResponseException.BadRequest("Employee already verified");
        }
        UserAccount user = new UserAccount();
        user.setUsername(userAccount.username());
        user.setPassword(passwordEncoder.encode(userAccount.password()));
        user.setEmployee(employee);
        employee.setVerified(true);
        employee.setToken(null);
        userAccountRepo.save(user);
        employeeRepo.save(employee);

    }

    public UserAccount updateOne(UUID userId, SignupRequest userAccount) {
        return null;
    }

    public List<UserAccount> findAll() {
        return userAccountRepo.findAll();
    }

    public void deleteOne(UUID userId) {

    }

    /// first login without email sender

    public String login(LoginRequest loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.username(),
                        loginRequest.password()
                )
        );

        UserAccount user = userAccountRepo.findByUsername(loginRequest.username()).
                orElseThrow(() -> CustomResponseException.BadRequest("Please verify the credentials"));
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("role", user.getRole());
        return jwtHelper.generateToken(claims, user);

    }

    @Transactional
    public void initiatePasswordReset(ResetPasword resetPasword) {
        String username = resetPasword.username();
        UserAccount user = userAccountRepo.findByUsername(username.trim())
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("User not found with name: " + username.trim()));
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("userName", user.getUsername());
//        claims.put("userName", user.getUsername());
        String token = jwtHelper.generateToken(claims, user);
        LocalDateTime expiry = LocalDateTime.now().plusMinutes(10);
        PasswordResetToken resetToken = new PasswordResetToken();
        resetToken.setToken(token);
        resetToken.setExpiryDate(expiry);
        resetToken.setUser(user);
        try {
            emailService.sendAccountPasswordResetEmail(user.getEmployee().getEmail(), token);
            passwordResetRepo.save(resetToken);
        } catch (DataIntegrityViolationException e) {

            throw CustomResponseException.BadRequest(
                    e.getMessage());

        } catch (MailException e) {

            throw CustomResponseException.InternalServerError(
                    "Token email sending failed");

        }

    }

    @Transactional
    public void resetPassword(ResetPaswordRequest resetPasword) {
        PasswordResetToken resetToken = passwordResetRepo.findByToken(resetPasword.token())
                .orElseThrow(() -> CustomResponseException.BadRequest("Invalid token"));
        boolean isTokenExpired = resetToken.getExpiryDate().isBefore(LocalDateTime.now());
        if (isTokenExpired || resetToken.isExpired()) {
            //passwordResetRepo.delete(resetToken);
//            resetToken.setExpired(true);
            throw CustomResponseException.BadRequest("Token has expired , request a new one");

        }
        UserAccount user = resetToken.getUser();
        user.setPassword(passwordEncoder.encode(resetPasword.password()));
        try {
            userAccountRepo.save(user);
            resetToken.setExpired(true);
            passwordResetRepo.save(resetToken);
        } catch (DataIntegrityViolationException e) {
            throw CustomResponseException.BadRequest("data is isnt saved");
        }


    }
}
//return User.builder()
//        .username(user.getUsername())
//        .password(user.getPassword())
//        .roles(user.getRole())
//        .accountExpired(false)
//        .accountLocked(false)
//        .credentialsExpired(false)
//        .disabled(false)
//        .build();
