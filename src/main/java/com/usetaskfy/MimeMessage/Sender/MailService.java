package com.usetaskfy.MimeMessage.Sender;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class MailService {

    private final JavaMailSender mailSender;


    @Async
    public CompletableFuture<ResponseEntity<String>> sendMail(MailMessage message) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
            helper.setTo(message.getTo());
            helper.setSubject(message.getSubject());
            helper.setText(message.getContent(), message.isShowHtml());
            helper.addInline("logoImage", new ClassPathResource("static/logo.png"));
            mailSender.send(mimeMessage);

            return CompletableFuture.completedFuture(
                    ResponseEntity.ok().body(message.getTo() + " Message sent successfully")
            );
        } catch (Exception e) {
            return CompletableFuture.completedFuture(
                    ResponseEntity.internalServerError().body("Message sending failed")
            );
        }
    }

}
