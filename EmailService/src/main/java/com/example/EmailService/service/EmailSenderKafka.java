package com.example.EmailService.service;

import com.example.EmailService.data.MailDto;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailSenderKafka {
        private final EmailSender emailSender;

    @KafkaListener(topics = "email-topic", groupId = "email-group")
    public void consume(MailDto mailDto) {
        emailSender.sendEmail(mailDto.getReceiver(), mailDto.getMessage());
    }
}
