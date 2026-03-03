package com.example.OrderService.data.DTOs;

import lombok.Data;

@Data
public class VerifyPickupDropOrderDTO {

    private Long orderId;

    private String otp;
}
