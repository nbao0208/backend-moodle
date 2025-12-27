package com.self.moodlebackend.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class MailService {
  private final JavaMailSender javaMailSender;

  public void sentSimpleMail(String toMail, String subject, String body) {
    log.info("Sending mail to: " + toMail + " with subject: " + subject + " and body: " + body);
    SimpleMailMessage message = new SimpleMailMessage();
    message.setTo(toMail);
    message.setSubject(subject);
    message.setText(body);
    javaMailSender.send(message);
    log.info("Mail sent successfully to" + toMail);
  }
}
