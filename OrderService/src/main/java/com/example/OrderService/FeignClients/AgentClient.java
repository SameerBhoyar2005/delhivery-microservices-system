package com.example.OrderService.FeignClients;

import com.example.OrderService.data.DTOs.DelhiveryAgent;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(url = "http://localhoat:8082",name = "agent-service")
public interface AgentClient {
    @GetMapping("/agent/getAgentForClients")
     DelhiveryAgent getAgent(String email);

}
