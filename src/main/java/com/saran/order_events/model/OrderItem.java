package com.saran.order_events.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record OrderItem(@NotBlank String sku, @Positive int quantity, @NotNull @Positive BigDecimal price) {

}
