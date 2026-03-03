package com.example.OrderService.data.DTOs;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MailDto {
    private String receiver;
    
    private String message;
}
