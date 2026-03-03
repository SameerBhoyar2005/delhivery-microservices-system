package com.example.AgentService.service;


import com.example.AgentService.FeignClients.EmailFeign;
import com.example.AgentService.FeignClients.OrderClient;
import com.example.AgentService.data.*;
import com.example.AgentService.data.DTOs.*;
import com.example.AgentService.repository.AgentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class AgentAccount {

    private final AgentRepository agentRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailFeign emailFeign;
    private final OrderClient orderClient;
    private final KafkaMailSender kafkaMailSender;

    Map<String, DelhiveryAgent> tempAgent = new HashMap<>();

    public String generateOtp() {
        return String.valueOf((int)(Math.random() * 900000) + 100000);
    }
    private String otp = generateOtp();

    public ResponseEntity<?> createAgentAccount(@NotNull DelhiveryAgent delhiveryAgent) {
        String email = delhiveryAgent.getEmail();
        String encodedPassword = passwordEncoder.encode(delhiveryAgent.getPassword());
        delhiveryAgent.setPassword(encodedPassword);
        tempAgent.put(email,delhiveryAgent);

        MailDto info = MailDto.builder()
                .message(otp)
                .receiver(email)
                .build();

        return emailFeign.sendEmail(info);
    }

    public ResponseEntity<String> verifyAgent(String email, String agentOtp) {
        if(otp.equals(agentOtp)){
            DelhiveryAgent verifiedAgent = tempAgent.get(email);
            verifiedAgent.setVerified(true);
            agentRepository.save(verifiedAgent);
            tempAgent.remove(email);

            MailDto info = MailDto.builder()
                    .message("YOUR ACCOUNT VERIFIED SUCCESSFULLY")
                    .receiver(email)
                    .build();
            kafkaMailSender.sendMail(info);

            return new ResponseEntity<>("Verified Successfully",HttpStatus.ACCEPTED);
        }else {
            return new ResponseEntity<>("AGENT NOT VERIFIED CHECK OTP",HttpStatus.BAD_REQUEST);
        }
    }


    public AgentaDtoForClients getAgentForClient(String email) {
        DelhiveryAgent agent = agentRepository.findByEmail(email);
        if (agent != null){
            AgentaDtoForClients agentaDtoForClients = AgentaDtoForClients.builder()
                    .Id(agent.getId())
                    .name(agent.getName())
                    .Mobile(agent.getMobile())
                    .VehicleNo(agent.getVehicleNo())
                    .email(agent.getEmail())
                    .build();
            return agentaDtoForClients;
        }else {
            throw new RuntimeException("Agent Not Found");
        }
    }

    public List<OrdersDto> getAllOrders(String email) {
        return orderClient.getOrdersByAgent(email);
    }

    @Transactional
    public void setDocumentStatus(String emailId) {
        DelhiveryAgent agent = agentRepository.findByEmail(emailId);
        MailDto info = MailDto.builder()
                .message("YOUR DOCUMENTS VERIFIED SUCCESSFULLY")
                .receiver(emailId)
                .build();
        kafkaMailSender.sendMail(info);
        agent.setDocumentVerification(Boolean.TRUE);
    }
}
