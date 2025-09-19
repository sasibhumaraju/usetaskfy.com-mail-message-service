package com.usetaskfy.MimeMessage.Sender;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class MimeMessageSenderApplication {

	public static void main(String[] args) {
		SpringApplication.run(MimeMessageSenderApplication.class, args);
	}

}
