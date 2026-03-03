package com.example.OrderService.service;

import com.example.OrderService.FeignClients.AgentClient;
import com.example.OrderService.FeignClients.EmailFeign;
import com.example.OrderService.FeignClients.UserClient;
import com.example.OrderService.data.DTOs.*;
import com.example.OrderService.data.Orders;
import com.example.OrderService.repository.OrderRepository;
import com.example.OrderService.utils.DtoMapper;
import com.example.OrderService.utils.OrderStatus;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final DtoMapper dtoMapper;
    private final UserClient userClient;
    private final EmailFeign emailFeign;
    private final AgentClient agentClient;
    private final BreachedProcessing breachedProcessing;
    private final KafkaMailSender kafkaMailSender;

    Map<String, Orders> unVerifedOrders = new HashMap<>();

    public String generateOtp() {
        return String.valueOf((int)(Math.random() * 900000) + 100000);
    }

    private final String senderOtp = generateOtp();
    private final String receiverOtp = generateOtp();

    String pickupOtp = generateOtp();
    String dropOtp = generateOtp();

    public ResponseEntity<?> palceOrder(PlaceOrderDTO orderDTO, String senderMail) throws BadRequestException {


      UserDto sender = userClient.getUser(senderMail);
      UserDto receiver = userClient.getUser(orderDTO.getReceiverMail());

      Orders order = new Orders();
      order.setSenderMail(senderMail);
      order.setReceiverMail(orderDTO.getReceiverMail());
      order.setPickupAddress(orderDTO.getPickupAddress());
      order.setDropAddress(orderDTO.getDropAddress());
      order.setInstructions(orderDTO.getInstructions());
      order.setStatus(OrderStatus.Ordered);
      unVerifedOrders.put(senderOtp,order);

        MailDto info = MailDto.builder()
                .message("Otp for parcel conformation"+senderOtp)
                .receiver(sender.getEmail())
                .build();

        return emailFeign.sendEmail(info);
    }

    public String conformOrder(OtpVerification otpVerification){
        if(otpVerification.getOtp().equals(senderOtp)){
            orderRepository.save(unVerifedOrders.get(senderOtp));
            unVerifedOrders.remove(senderOtp);
            return " Parcel Verified Successfully ";
        }else {
            return " Parcel Not verified ";
        }
    }


    public ResponseEntity<?> unAssignedOrders() {
        List<Orders> orders = orderRepository.findAllBystatus(OrderStatus.valueOf("Ordered"));
        if(orders.isEmpty()){
            return new ResponseEntity<>("There are no OrdersDto Placed Yet", HttpStatus.NO_CONTENT);
        }
        List<PlaceOrderDTO> placedOrdered = orders.stream()
                .map(dtoMapper::placedOrders)
                .toList();
        return new ResponseEntity<>(placedOrdered,HttpStatus.OK);
    }


    public ResponseEntity<?> selectOrder(@NotNull ResponseOrderDTO responseOrderDTO, String agentMail) {
        Optional<Orders> order = orderRepository.findById(responseOrderDTO.getOrderId());
        Optional<DelhiveryAgent> optionalAgent = Optional.ofNullable(agentClient.getAgent(agentMail));
        DelhiveryAgent agent = optionalAgent.get();
        Orders orderEntity = order.get();

        String senderEmail = orderEntity.getSenderMail();

        MailDto info = MailDto.builder()
                .message("DELIVERY AGENT ASSIGNED TO YOU SHARE THIS OTP TO AGENT "+ pickupOtp)
                .receiver(senderEmail)
                .build();
        kafkaMailSender.sendMail(info);
//        emailFeign.sendEmail(info);

       orderEntity.setPickupOtp(pickupOtp);
       orderEntity.setStatus(OrderStatus.Assigned);
       orderEntity.setAgentMail(agent.getEmail());

        AssignedOrderDto assignedParcel = dtoMapper.assignedOrderResponse(orderEntity);
        return new ResponseEntity<>(assignedParcel,HttpStatus.OK);
    }

    @Transactional
    public ResponseEntity<?> pickupOrder(@NotNull VerifyPickupDropOrderDTO pickupOrderDTO) {
        Optional<Orders> optionalOrder = orderRepository.findById(pickupOrderDTO.getOrderId());
        Orders order = optionalOrder.get();
        Long senderId = userClient.getUser(order.getSenderMail()).getId();
        String savedPickupOtp =  order.getPickupOtp();
        String senderName = userClient.getUser(order.getSenderMail()).getName();
        String receiverEmail = order.getReceiverMail();
        if (!savedPickupOtp.equals(pickupOrderDTO.getOtp())){
            return new ResponseEntity<>("WRONG OTP",HttpStatus.UNAUTHORIZED);
        }
        order.setStatus(OrderStatus.pickuped);
        order.setPickupTime(LocalDateTime.now());
        order.setDropOtp(dropOtp);
        MailDto info = MailDto.builder()
                .message("YOU HAVE A ORDER FROM "+ senderName +" "+ senderId + ". PLEASE CHECK YOUR ORDER AND VERIFY BY OTP " + dropOtp)
                .receiver(receiverEmail)
                .build();
        kafkaMailSender.sendMail(info);

//        emailFeign.sendEmail(info);
        return new ResponseEntity<>("ORDER PICKED UP SUCCESSFULLY", HttpStatus.OK);
    }

    public ResponseEntity<?> dropOrder(@NotNull VerifyPickupDropOrderDTO dropOrderDTO) {
        Optional<Orders> optionalOrder = orderRepository.findById(dropOrderDTO.getOrderId());
        Orders order = optionalOrder.get();
        String savedDropOtp = order.getDropOtp();
        if (!savedDropOtp.equals(dropOrderDTO.getOtp())){
            return new ResponseEntity<>("WRONG OTP",HttpStatus.UNAUTHORIZED);
        }
        order.setStatus(OrderStatus.received);
        order.setDropTime(LocalDateTime.now());
        return new ResponseEntity<>("ORDER DROPPED SUCCESSFULLY", HttpStatus.OK);
    }

    public List<OrdersDto> getOrdersByAgent(String email) {
        return orderRepository.findAllByAgentMail(email);
    }

    @Transactional
    public ResponseEntity<?> cancelOrder(Long orderId) {
        Orders order = orderRepository.getReferenceById(orderId);
        order.setStatus(OrderStatus.cancelld);
        MailDto info = MailDto.builder()
                .message("You Cancelled you parcel of ID " + order.getId())
                .receiver(order.getSenderMail())
                .build();
        kafkaMailSender.sendMail(info);

        return ResponseEntity.ok("Order Cancled");
    }

    @Scheduled(fixedDelay = 1800000)
    public void checkSlaBreaches() {
        breachedProcessing.findBreachedOrders();
    }

    @Transactional
    public ResponseEntity<?> retryOrder(Long orderId) {
        Orders order = orderRepository.getReferenceById(orderId);
        order.setStatus(OrderStatus.Ordered);
        return ResponseEntity.ok("Order Reattempted");
    }
}
