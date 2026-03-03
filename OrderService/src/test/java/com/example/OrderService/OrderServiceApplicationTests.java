package com.example.OrderService;

import com.example.OrderService.data.DTOs.MailDto;
import com.example.OrderService.service.KafkaMailSender;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class OrderServiceApplicationTests {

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
