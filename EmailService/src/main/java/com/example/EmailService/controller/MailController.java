package com.example.EmailService.controller;

import com.example.EmailService.data.MailDto;
import com.example.EmailService.service.EmailSender;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/mailSender")
public class MailController {

    private final EmailSender emailSender;

    @PostMapping("sendMail")
    public ResponseEntity<?> sendEmail(@RequestBody MailDto mailDto){
        return new ResponseEntity<>(emailSender.sendEmail(mailDto.getReceiver(),mailDto.getMessage()), HttpStatus.OK);
    }

}
