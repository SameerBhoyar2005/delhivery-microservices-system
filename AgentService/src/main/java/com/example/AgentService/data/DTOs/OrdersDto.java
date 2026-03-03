package com.example.AgentService.data.DTOs;

import com.example.AgentService.data.DelhiveryAgent;
import com.example.AgentService.utils.OrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
public class OrdersDto {

    private Long id;

    private Long senderId;

    private Long receiverId;

    private UserDto sender;

    private UserDto receiver;

    private DelhiveryAgent agent;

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
