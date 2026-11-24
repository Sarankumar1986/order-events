package com.saran.order_events.dto;

import com.saran.order_events.model.OrderItem;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record CreateOrderRequest(@NotBlank String customerId, @NotEmpty List<@Valid OrderItem> items) {
}
