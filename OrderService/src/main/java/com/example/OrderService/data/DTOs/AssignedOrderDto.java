package com.example.OrderService.data.DTOs;

import lombok.Data;

@Data
public class AssignedOrderDto {

    private Long orderId;

    private String senderMail;

    private String receiverMail;

    private String pickupLocation;

    private String dropLocation;

    private String senderMobile;

    private String receiverMobile;

    private String status;

    private String instructions;

    public AssignedOrderDto(Long orderId,String senderMail, String receiverMail, String pickupLocation, String dropLocation, String senderMobile, String receiverMobile, String status, String instructions) {
        this.orderId = orderId;
        this.senderMail = senderMail;
        this.receiverMail = receiverMail;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
        this.senderMobile = senderMobile;
        this.receiverMobile = receiverMobile;
        this.status = status;
        this.instructions = instructions;
    }
}
