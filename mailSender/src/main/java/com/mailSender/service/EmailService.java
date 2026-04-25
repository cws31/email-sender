package com.mailSender.service;

import com.mailSender.EmailDetail;

public interface EmailService {

    String simpleMailSender(EmailDetail emailDetail);

    String mailWithAttachement(EmailDetail emailDetail);

}
