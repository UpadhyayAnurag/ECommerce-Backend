package com.spring.ecommerce.model.dto;

public record OrderRequestItems(
        int productId,
        int quantity
) {
}
