package com.example.OrderService.controller;


import com.example.OrderService.data.DTOs.*;
import com.example.OrderService.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/placeorder")
    public ResponseEntity<?> placeOrder (@RequestBody PlaceOrderDTO orderDTO) throws BadRequestException {
        //Look for error SecurityContext holder and the error fixed temprory by taking email id of sender From dto
        //Have to take it from SecurityContextHolder.
//        Authentication authentication =
//                SecurityContextHolder.getContext().getAuthentication();
//        assert authentication != null;
//        String senderMail = authentication.getName();
//        if(Objects.equals(senderMail,orderDTO.getReceiverMail())){
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                    .body(Map.of("error","Sender And Receiver Cannot be same"));
//        }

        return ResponseEntity.ok(orderService.palceOrder(orderDTO,orderDTO.getSenderMail()));
    }

    @PostMapping("/conformOrder")
    public String conformOrder(@RequestBody OtpVerification otpbody){

        return orderService.conformOrder(otpbody);
    }


    @GetMapping("/unAssignedOrder")
    public ResponseEntity<?> unAssignedOrder() {
        return orderService.unAssignedOrders();
    }

    @PostMapping("/selectOrder")
    public ResponseEntity<?> selectOrder(@RequestBody ResponseOrderDTO responseOrderDTO){
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        String mail = authentication.getName();
        return orderService.selectOrder(responseOrderDTO, responseOrderDTO.getAgentMail());
    }

    @PostMapping("/pickupOrder")
    public ResponseEntity<?> pickupOrder(@RequestBody VerifyPickupDropOrderDTO pickupOrderDTO){
        return orderService.pickupOrder(pickupOrderDTO);
    }

    @PostMapping("/dropOrder")
    public ResponseEntity<?> dropOrder(@RequestBody VerifyPickupDropOrderDTO dropOrderDTO){
        return orderService.dropOrder(dropOrderDTO);
    }

    @GetMapping("/getOrdersByAgent/{email}")
    public List<OrdersDto> getOrdersByAgent (@PathVariable String email){
        return orderService.getOrdersByAgent(email);
    }

    @PutMapping("/cancelOrder")
    public ResponseEntity<?> cancelOrder(Long orderId){
        return orderService.cancelOrder(orderId);
    }

    @PutMapping("/retryOrder")
    public ResponseEntity<?> retryOrder(Long orderId){
        return orderService.retryOrder(orderId);
    }
}
