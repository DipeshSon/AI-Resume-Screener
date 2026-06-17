package com.resume.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendSelectionMail(
            String to,
            String name) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(to);
        message.setSubject("Interview Shortlisted");

        message.setText(
                "Hello " + name +
                        ",\n\nCongratulations! " +
                        "You have been shortlisted."
        );

        mailSender.send(message);
    }

    public void sendInterviewMail(
            String to,
            String name,
            String interviewer,
            String dateTime,
            String type) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(to);

        message.setSubject(
                "Interview Scheduled");

        message.setText(
                "Hello " + name + ",\n\n" +

                        "Your interview has been scheduled.\n\n" +

                        "Interview Type : " + type + "\n" +
                        "Interviewer : " + interviewer + "\n" +
                        "Date & Time : " + dateTime + "\n\n" +

                        "Best Regards,\n" +
                        "Resume Screener Team"
        );

        mailSender.send(message);
    }

    public void sendRejectionMail(
            String to,
            String name) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(to);

        message.setSubject(
                "Application Status");

        message.setText(
                "Hello " + name +
                        ",\n\nThank you for your interest." +
                        "\nAfter evaluation, we will not be moving forward." +
                        "\n\nBest Regards,\nResume Screener Team"
        );

        mailSender.send(message);
    }
}