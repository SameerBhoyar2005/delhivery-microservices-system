package com.example.AgentService.controller;



import com.example.AgentService.data.DTOs.AgentaDtoForClients;
import com.example.AgentService.data.DTOs.OrdersDto;
import com.example.AgentService.data.DelhiveryAgent;
import com.example.AgentService.data.DTOs.OtpVerification;
import com.example.AgentService.service.AgentAccount;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agent")
@RequiredArgsConstructor
public class AgentController {

    private final AgentAccount agentAccount;

    @PostMapping("/createAccount")
    public ResponseEntity<?> createAgentAccount(@RequestBody DelhiveryAgent delhiveryAgent){
        return agentAccount.createAgentAccount(delhiveryAgent);
    }

    @PostMapping("verifyAgent")
    public ResponseEntity<?> verifyUser(@RequestBody OtpVerification otpVerification){
        return agentAccount.verifyAgent(otpVerification.getEmail(),otpVerification.getOtp());
    }

    @GetMapping("/getAgentForClients")
    public AgentaDtoForClients getAgentForClients(@RequestBody String email){
        return agentAccount.getAgentForClient(email);
    }

    @GetMapping("/showAllClearedOrders/{email}")
    public List<OrdersDto> getAllOrders(@PathVariable String email){
        return agentAccount.getAllOrders(email);
    }

}
