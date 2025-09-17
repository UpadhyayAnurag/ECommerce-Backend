package com.spring.ecommerce.model.dto;

import java.util.List;

public record OrderRequest(
        String customerName,
        String customerEmail,
        List<OrderRequestItems> items
) {
}
