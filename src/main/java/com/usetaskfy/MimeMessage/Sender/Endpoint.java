package com.usetaskfy.MimeMessage.Sender;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RequiredArgsConstructor
@RequestMapping("api/v1/sendMimeMessage")
@RestController
public class Endpoint {

    private final MailService mailService;

    @PostMapping
    public CompletableFuture<ResponseEntity<String>> sendMailMessage(@RequestBody MailMessage mailMessage) {
        System.out.println("this is original endpoint catcher");
        return mailService.sendMail(mailMessage);
    }
}
