package com.klu.fsad.skill;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;
import java.io.File;

@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;

    public String sendMail(String to, String subject, String text) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, false);

            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(text);

            mailSender.send(message); // IMPORTANT

            return "Simple Email Sent Successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public String sendMailAttachment(String to, String subject, String text, String path) {
        try {
            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(message, true); // attachment enabled

            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(text);

            File file = new File(path);
            helper.addAttachment(file.getName(), file);

            mailSender.send(message);

            return "Mail with Attachment Sent Successfully";

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}