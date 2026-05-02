package com.klu.fsad.skill;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mail")
public class MailController {

    @Autowired
    private MailService mailService;

    @PostMapping("/send")
    public String sendSimpleMail(
            @RequestParam String to,
            @RequestParam String subject,
            @RequestParam String text) {

        return mailService.sendMail(to, subject, text);
    }

    @PostMapping("/attachment")
    public String sendMailWithAttachment(
            @RequestParam String to,
            @RequestParam String subject,
            @RequestParam String text,
            @RequestParam String path) {

        return mailService.sendMailAttachment(to, subject, text, path);
    }
}