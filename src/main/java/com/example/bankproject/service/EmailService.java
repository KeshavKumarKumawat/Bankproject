package com.example.bankproject.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender; // Built-in email sender

    public void sendVerificationEmail(String to, String accountNumber,double databaseBalance,double amount) {
        String subject = "Verify your email";
//        String body = "Check the email:";
        String body = "Dear Customer,\n\n" +
                "Your account (" + accountNumber + ") has been updated.\n" +
                "Transaction Amount: ₹" + amount + "\n" +
                "Current Balance: ₹" + databaseBalance + "\n\n" +
                "Thank you,\nBank Management System";

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("mehakbatra496@gmail.com");         // Email recipient
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message); //Sends the email
    }
}
