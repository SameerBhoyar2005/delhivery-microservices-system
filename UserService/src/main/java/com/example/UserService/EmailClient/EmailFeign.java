package com.example.UserService.EmailClient;

import com.example.UserService.Data.MailDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(url = "http://localhoat:8084",name = "email-service")
public interface EmailFeign {

    @PostMapping("/mailSender/sendMail")
    public ResponseEntity<?> sendEmail(@RequestBody MailDto mailDto);


}
