package com.example.AgentService;

import com.example.AgentService.data.DTOs.MailDto;
import com.example.AgentService.service.KafkaMailSender;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AgentServiceApplicationTests {

    @Autowired
    KafkaMailSender kafkaMailSender;

	@Test
	void contextLoads() {
	}

    @Test
    public void testKafkaMail(){
        MailDto info = MailDto.builder()
                .message("Checking kafka mail sender")
                .receiver("sameerbhoyar69@gmail.com")
                .build();
        kafkaMailSender.sendMail(info);
    }
}
