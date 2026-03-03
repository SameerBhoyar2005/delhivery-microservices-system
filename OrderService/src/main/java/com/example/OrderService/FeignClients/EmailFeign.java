package com.example.OrderService.FeignClients;


import com.example.OrderService.data.DTOs.MailDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(url = "http://localhoat:8084",name = "email-service")
public interface EmailFeign {

    @PostMapping("/mailSender/sendMail")
    public ResponseEntity<?> sendEmail(@RequestBody MailDto mailDto);


}
