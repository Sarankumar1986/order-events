package com.saran.order_events.dto;

import com.saran.order_events.model.Order;
import com.saran.order_events.model.OrderItem;
import com.saran.order_events.model.OrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderResponse(String id, String customerId, List<OrderItem> items, BigDecimal total,
                            OrderStatus status, Instant createdAt) {


    public static OrderResponse response(Order order) {
        return new OrderResponse(order.getId(),
                order.getCustomerId(),
                order.getItems(),
                order.getTotal(),
                order.getStatus(),
                order.getCreatedAt())
                ;
    }
}