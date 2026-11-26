package com.saran.order_events.controller;

import com.saran.order_events.dto.CreateOrderRequest;
import com.saran.order_events.dto.OrderResponse;
import com.saran.order_events.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> startOrder(@Valid @RequestBody CreateOrderRequest request) {
        OrderResponse response = orderService.placeOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
 //     return ResponseEntity.status(HttpStatus.CREATED).body(orderService.placeOrder(request));
    }

    @GetMapping("/{id}")
    public OrderResponse getOrder(@PathVariable String id){
        OrderResponse response = orderService.getOrder(id);
        return response;
//      return orderService.getOrder(id);
    }

}
