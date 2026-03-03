package com.example.AgentService.controller;

import com.example.AgentService.data.DelhiveryAgent;
import com.example.AgentService.repository.AgentRepository;
import com.example.AgentService.service.AgentAccount;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/agent")
public class DocumentVerificationController {
    private final AgentRepository agentRepository;
    private final WebClient webclient;
    private AgentAccount agentAccount;

    @PostMapping("/verifyDocuments")
    public Mono<String> verifyDocuments(@RequestParam String panNumber,
                                        @RequestParam String emailId,
                                        @RequestParam String vehicleNo,
                                        @RequestParam MultipartFile panImage,
                                        @RequestParam MultipartFile rcIamge) throws IOException {
        MultiValueMap<String,Object> body = new LinkedMultiValueMap<String, Object>();
//        DelhiveryAgent agent =  agentRepository.findByEmail(emailId);
//        String vehicleNumber = agent.getVehicleNo();

        body.add("pannumber",panNumber);
        body.add("rcnumber", vehicleNo);
        body.add("email", emailId);
        body.add("panimage", new ByteArrayResource(panImage.getBytes()){
            @Override
            public String getFilename(){
                return panImage.getOriginalFilename();
            }
        });

        body.add("rcimage", new ByteArrayResource(rcIamge.getBytes()){
            @Override
            public  String getFilename(){
                return rcIamge.getOriginalFilename();
            }
        });

            Mono<String> status= webclient.post()
                    .uri("http://localhost:8000/verifydocumnets")
                    .contentType(MediaType.MULTIPART_FORM_DATA)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(String.class);

            if (status.equals("verified")){
                agentAccount.setDocumentStatus(emailId);
                return status;
            }else{
                return status;
            }

    }


}
