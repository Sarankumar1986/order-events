package com.saran.order_events.controller;

import com.saran.order_events.dto.OrderResponse;
import com.saran.order_events.model.OrderStatus;
import com.saran.order_events.service.OrderService;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.kafka.annotation.EnableKafkaStreams;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    OrderService orderService;

    @Test
    void createOrder_badPayload_returns400() throws Exception{
        mockMvc.perform(post("/api/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        { "customerId": "", "items": [] }
                        """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.customerId").value("must not be blank"));
    }

    @Test
    void createOrder_valid_returns201() throws Exception{
        // Arrange – script the fake service
        OrderResponse fakeResponse = new OrderResponse(
                "o1", "C100", List.of(),
                new BigDecimal("21.00"), OrderStatus.CREATED, Instant.now());

        when(orderService.placeOrder(any())).thenReturn(fakeResponse);

        // Act + Assert
        mockMvc.perform(post("/api/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"customerId": "C100",
                        "items":[ { "sku": "SKU-1", "quantity": 2, "price": 10.50 } ] }
                """))
                .andExpect(status().isCreated())
                 .andExpect(jsonPath("$.id").value("o1"))
                .andExpect(jsonPath("$.status").value("CREATED"));
    }

}