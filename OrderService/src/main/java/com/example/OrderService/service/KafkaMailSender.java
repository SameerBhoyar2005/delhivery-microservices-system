package com.example.OrderService.service;

import com.example.OrderService.data.DTOs.MailDto;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaMailSender {

    private final KafkaTemplate<String, MailDto> kafkaTemplate;

    public void sendMail(MailDto mailDto){
        kafkaTemplate.send("email-topic", mailDto);
    }

}
