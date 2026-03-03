package com.example.OrderService.service;

import com.example.OrderService.data.DTOs.MailDto;
import com.example.OrderService.data.Orders;
import com.example.OrderService.repository.OrderRepository;
import com.example.OrderService.utils.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BreachedProcessing {
    private final OrderRepository orderRepository;
    private final KafkaMailSender kafkaMailSender;

    public void  findBreachedOrders() {
        LocalDateTime threshold = LocalDateTime.now().minusMinutes(30);

        List<Orders> breachedOrders = orderRepository.findOrdersBreached(threshold);

        for (Orders order : breachedOrders) {
            order.setStatus(OrderStatus.failed);
            MailDto info = MailDto.builder()
                    .message("Your parcel of ID " + order.getId() + " is failed because delivery agent didnt accept that. " +
                            "So please reattempt that parcel")
                    .receiver(order.getSenderMail())
                    .build();
            kafkaMailSender.sendMail(info);
        }
   }
}
