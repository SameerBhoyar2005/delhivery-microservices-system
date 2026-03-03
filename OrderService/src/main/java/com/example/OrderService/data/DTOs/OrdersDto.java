package com.example.OrderService.data.DTOs;


import com.example.OrderService.utils.OrderStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.time.LocalDateTime;

@Data
public class OrdersDto {

    private Long id;

    private Long senderId;

    private Long receiverId;

    private String senderMail;

    private String receiverMail;

    private String agentMail;

    private String pickupAddress;

    private String dropAddress;

    private LocalDateTime placedAt;

    private LocalDateTime droppedAt;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private String instructions;

    private String pickupOtp;

    private String dropOtp;

    private LocalDateTime pickupTime;

    private LocalDateTime dropTime;

}
