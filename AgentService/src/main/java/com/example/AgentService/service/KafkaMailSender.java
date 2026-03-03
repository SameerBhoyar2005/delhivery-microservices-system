package com.example.AgentService.service;

import com.example.AgentService.data.DTOs.MailDto;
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
