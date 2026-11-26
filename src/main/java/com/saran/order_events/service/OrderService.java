package com.saran.order_events.service;

import com.saran.order_events.dto.CreateOrderRequest;
import com.saran.order_events.dto.OrderResponse;
import com.saran.order_events.exception.OrderNotFoundException;
import com.saran.order_events.model.Order;
import com.saran.order_events.model.OrderItem;
import com.saran.order_events.model.OrderStatus;
import com.saran.order_events.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderResponse placeOrder(CreateOrderRequest createOrderRequest){
        Order newOrder = createOrderNew(createOrderRequest);
        Order saveOrder = storeOrder(newOrder);
        return sendResponse(saveOrder);
    }

    private Order createOrderNew(CreateOrderRequest createOrderRequest){
        Order order = new Order();
        order.setCustomerId(createOrderRequest.customerId());
        order.setStatus(OrderStatus.CREATED);
        order.setItems(createOrderRequest.items());
        order.setCreatedAt(Instant.now());
        order.setTotal(calculateTotal(createOrderRequest.items()));
        return order;
    }

    private BigDecimal calculateTotal(List<OrderItem> items){
        return items.stream()
                .map(i -> i.price().multiply(BigDecimal.valueOf(i.quantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private Order storeOrder(Order newOrder){
       return orderRepository.save(newOrder);
    }

    private OrderResponse sendResponse(Order saveOrder){
        return OrderResponse.response(saveOrder);
    }

    public OrderResponse getOrder(String id) {
        return orderRepository.findById(id)
                .map(OrderResponse::response)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

}
