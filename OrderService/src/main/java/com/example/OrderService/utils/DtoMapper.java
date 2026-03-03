package com.example.OrderService.utils;

import com.example.OrderService.FeignClients.UserClient;
import com.example.OrderService.data.DTOs.AssignedOrderDto;
import com.example.OrderService.data.DTOs.PlaceOrderDTO;
import com.example.OrderService.data.DTOs.ResponseOrderDTO;
import com.example.OrderService.data.Orders;
import org.springframework.stereotype.Component;

@Component
public class DtoMapper {
    UserClient userClient;
    public PlaceOrderDTO placedOrders(Orders orders){
        Long orderId = orders.getId();

        String senderMail = orders.getSenderMail();

        String receiverMail = orders.getReceiverMail();

        String pickupAddress = orders.getPickupAddress();

        String dropAddress = orders.getDropAddress();

        String instructions = orders.getInstructions();

        return new PlaceOrderDTO(orders.getId(),senderMail,receiverMail,pickupAddress,dropAddress,instructions);
    }

    public ResponseOrderDTO mapToOrder(Orders orders){
        Long orderId = orders.getId();

        String senderMail = orders.getSenderMail();

        String receiverMail = orders.getReceiverMail();

        String pickupAddress = orders.getPickupAddress();

        String dropAddress = orders.getDropAddress();

        String instructions = orders.getInstructions();

        String status = String.valueOf(orders.getStatus());

        String agentMail = orders.getAgentMail();

        return new ResponseOrderDTO(orderId,agentMail,senderMail,receiverMail,pickupAddress,dropAddress,instructions,status);
    }

    public AssignedOrderDto assignedOrderResponse(Orders orders){
        Long orderId = orders.getId();

        String senderMail = orders.getSenderMail();

        String receiverMail = orders.getReceiverMail();

        String senderMobile = userClient.getUser(orders.getSenderMail()).getMobile();

        String receiverMobile = userClient.getUser(orders.getReceiverMail()).getMobile();

        String pickupAddress = orders.getPickupAddress();

        String dropAddress = orders.getDropAddress();

        String instructions = orders.getInstructions();

        String status = String.valueOf(orders.getStatus());

        return new AssignedOrderDto(orderId,senderMail,receiverMail,senderMobile,
                receiverMobile,pickupAddress,dropAddress,instructions,status);
    }

}
