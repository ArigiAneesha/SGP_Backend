package com.sgp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String username;

    public void sendEmail(String to, String subject, String body) {

        System.out.println("Mail Username = " + username);
        System.out.println("Env Username = " + System.getenv("MAIL_USERNAME"));
        System.out.println("Password Exists = " + (System.getenv("MAIL_PASSWORD") != null));

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }
}