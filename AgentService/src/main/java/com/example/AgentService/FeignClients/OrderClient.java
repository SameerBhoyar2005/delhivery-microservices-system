package com.example.AgentService.FeignClients;

import com.example.AgentService.data.DTOs.OrdersDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(url = "http://localhoat:8083",name = "email-service")
public interface OrderClient {

    @GetMapping("/orders/getOrdersByAgent/{email}")
    List<OrdersDto> getOrdersByAgent (@PathVariable String email);
}
