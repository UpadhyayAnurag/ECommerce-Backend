package com.spring.ecommerce.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record OrderRequest(
        String customerName,
        @JsonProperty("email")
        String customerEmail,
        List<OrderRequestItems> items
) {
}
