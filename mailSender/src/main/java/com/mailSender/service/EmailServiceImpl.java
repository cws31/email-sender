package com.mailSender.service;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.mailSender.EmailDetail;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String sender;

    @Override
    public String simpleMailSender(EmailDetail emailDetail) {

        try {
            SimpleMailMessage mailMessage = new SimpleMailMessage();
            mailMessage.setTo(emailDetail.getReciever());
            mailMessage.setFrom(sender);
            mailMessage.setSubject(emailDetail.getSubject());
            mailMessage.setText(emailDetail.getMsgBody());

            javaMailSender.send(mailMessage);

            return "mail sent successfully";
        } catch (Exception ex) {
            return "error while sending the mail" + ex.getMessage();
        }

    }

    @Override
    public String mailWithAttachement(EmailDetail emailDetail) {

        MimeMessage mimeMessage = javaMailSender.createMimeMessage();

        MimeMessageHelper helper;
        try {
            helper = new MimeMessageHelper(mimeMessage, true);
            helper.setFrom(sender);
            helper.setText(emailDetail.getMsgBody());
            helper.setTo(emailDetail.getReciever());
            helper.setSubject(emailDetail.getSubject());

            FileSystemResource file = new FileSystemResource(new File(emailDetail.getAttachment()));

            helper.addAttachment(file.getFilename(), file);

            javaMailSender.send(mimeMessage);

            return "mail sent successfully";
        } catch (MessagingException ex) {
            return "error while ssending the mail " + ex.getMessage();
        }

    }

    @Scheduled(fixedRate = 60000)
    public void sheduleedMailTesting() {
        try {

            SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
            simpleMailMessage.setTo("gautamrocky909621@gmail.com");
            simpleMailMessage.setFrom("smarthabittracker31@gmail.com");
            simpleMailMessage.setSubject("simplle email send testing");
            simpleMailMessage
                    .setText("this is email about simle email testing while exploring the scheduling in spring boot 1");
            javaMailSender.send(simpleMailMessage);
        } catch (Exception ex) {
            System.out.println("error while sending the mail" + ex.getMessage());
        }

    }
}
