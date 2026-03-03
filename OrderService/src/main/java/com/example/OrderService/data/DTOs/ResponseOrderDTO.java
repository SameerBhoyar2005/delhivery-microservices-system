package com.example.OrderService.data.DTOs;


import lombok.Data;

@Data
public class ResponseOrderDTO {
    private Long orderId;

    private String agentMail;

    private String senderMail;

    private String receiverMail;

    private String pickupAddress;

    private String dropAddress;

    private String instructions;

    private String status;

    public ResponseOrderDTO(Long orderId, String agentMail, String senderMail, String receiverMail, String pickupAddress, String dropAddress, String instructions, String status) {
        this.orderId = orderId;
        this.receiverMail = receiverMail;
        this.senderMail = senderMail;
        this.agentMail = agentMail;
        this.pickupAddress = pickupAddress;
        this.dropAddress = dropAddress;
        this.instructions = instructions;
        this.status = status;
    }

}
