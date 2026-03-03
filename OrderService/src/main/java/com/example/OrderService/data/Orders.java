package com.example.OrderService.data;


import com.example.OrderService.utils.OrderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String senderMail;


    private String receiverMail;


    private String agentMail;

    private String pickupAddress;

    private String dropAddress;

    @CreationTimestamp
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
