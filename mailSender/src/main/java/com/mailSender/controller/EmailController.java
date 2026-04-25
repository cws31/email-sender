package com.mailSender.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mailSender.EmailDetail;
import com.mailSender.service.EmailServiceImpl;

@RestController
@RequestMapping("/api/mail/send")
public class EmailController {

    @Autowired
    private EmailServiceImpl emailServiceImpl;

    @PostMapping("/simple")
    public ResponseEntity<String> senSimpleMain(@RequestBody EmailDetail emailDetail) {
        return ResponseEntity.ok(emailServiceImpl.simpleMailSender(emailDetail));
    }

    @PostMapping("/attachment")
    public ResponseEntity<String> sendAttachment(@RequestBody EmailDetail emailDetail) {
        return ResponseEntity.ok(emailServiceImpl.mailWithAttachement(emailDetail));
    }

}
