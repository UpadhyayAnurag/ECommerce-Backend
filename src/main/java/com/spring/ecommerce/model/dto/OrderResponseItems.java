package com.spring.ecommerce.model.dto;

import java.math.BigDecimal;

public record OrderResponseItems(
        String productName,
        int quantity,
        BigDecimal totalPrice
) {
}
