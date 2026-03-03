package com.example.EmailService.data;

import lombok.Data;

@Data
public class MailDto {
    private String receiver;
    
    private String message;
}
