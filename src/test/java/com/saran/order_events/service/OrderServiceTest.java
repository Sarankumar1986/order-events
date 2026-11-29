package com.saran.order_events.service;

import com.saran.order_events.dto.CreateOrderRequest;
import com.saran.order_events.dto.OrderResponse;
import com.saran.order_events.exception.OrderNotFoundException;
import com.saran.order_events.model.Order;
import com.saran.order_events.model.OrderItem;
import com.saran.order_events.model.OrderStatus;
import com.saran.order_events.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    OrderRepository orderRepository;

    @InjectMocks
    OrderService orderService;

    @Test
    void getOrder_whenMissing_throwsNotFound(){

        //Act
        when(orderRepository.findById("abc")).thenReturn(Optional.empty());

        //Assert
        assertThrows(OrderNotFoundException.class, () -> orderService.getOrder("abc"));
    }

    @Test
    void placeOrder_calculatesTotal_andSaves(){

        OrderItem orderItem1 = new OrderItem("SKU-1", 2, new BigDecimal("10.00"));
        OrderItem orderItem2 = new OrderItem("SKU-2", 1, new BigDecimal("5.50"));
        CreateOrderRequest createOrderRequest = new CreateOrderRequest("C100", List.of(orderItem1, orderItem2));

        when(orderRepository.save(any(Order.class))).
                thenAnswer(invocation -> invocation.getArgument(0));

        //Act
        OrderResponse orderResponse = orderService.placeOrder(createOrderRequest);

        //Assert
        assertThat(orderResponse.total()).isEqualByComparingTo("25.50");
        assertThat(orderResponse.status()).isEqualTo(OrderStatus.CREATED);
        verify(orderRepository).save(any(Order.class));
    }
}