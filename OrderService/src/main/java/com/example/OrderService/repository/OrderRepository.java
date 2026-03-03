package com.example.OrderService.repository;

import com.example.OrderService.data.DTOs.OrdersDto;
import com.example.OrderService.data.Orders;
import com.example.OrderService.utils.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Orders,Long> {

    List<Orders> findAllBystatus(OrderStatus orderStatus);

    @Query("""
    SELECT o FROM Orders o
    WHERE o.senderMail = :mail OR o.receiverMail = :mail
""")
    List<Orders> findOrdersByMail(@Param("mail") String mail);

    List<OrdersDto> findAllByAgentMail(String email);

    @Query("""
        SELECT o FROM Orders o
        WHERE o.status IN ('Ordered')
        AND o.placedAt <= :thresholdTime
    """)
    List<Orders> findOrdersBreached(LocalDateTime thresholdTime);
}

