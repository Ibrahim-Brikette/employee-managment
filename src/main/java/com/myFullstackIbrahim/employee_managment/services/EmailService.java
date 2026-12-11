package com.myFullstackIbrahim.employee_managment.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Value("${backend.origin}")
    private String ORIGIN;
    @Value("${GMAIL_APP_EMAIL}")
    private String from;
    @Autowired
    private JavaMailSender mailSender;

    public void sendAccountCreationEmail(String to, String token) {
//        String link = ORIGIN + "auth/signup?token=" + token;
        String link = ORIGIN + "signup?token=" + token;
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(to);
        message.setSubject("Create your email! ");
        message.setText("Hi! please click this link below + \n" + link);
        mailSender.send(message);
    }

    public void sendAccountPasswordResetEmail(String to, String token) {
//        String link = ORIGIN + "auth/reset-password?token=" + token;
        String link = ORIGIN + "reset-password?token=" + token;
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(to);
        message.setSubject("Reset your account password! ");
        message.setText("Hi! please click this link below to reset your password + \n" + link);
        mailSender.send(message);
    }
}
