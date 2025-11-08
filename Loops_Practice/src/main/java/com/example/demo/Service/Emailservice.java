package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class Emailservice {

    @Autowired
    private JavaMailSender javaMailSender;  // Spring Boot auto-configures this!

    public void sendEmail(String to, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("ppspk7263@gmail.com");  // Same as username above
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);

        javaMailSender.send(message);

        System.out.println("✅ REAL EMAIL SENT SUCCESSFULLY TO: " + to);
        System.out.println("Subject: " + subject);
        System.out.println("----------------------------------");
    }
}