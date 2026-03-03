package com.example.OrderService.FeignClients;

import com.example.OrderService.data.DTOs.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(url = "http://localhoat:8081",name = "user-service")
public interface UserClient {

    @GetMapping("/user/getUserForClient")
    public UserDto getUser(String email);

}
