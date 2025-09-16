package com.spring.ecommerce.model.dto;

import java.time.LocalDate;
import java.util.List;

public record OrderResponse(
        int orderId,
        String customerName,
        String email,
        String status,
        LocalDate orderDate,
        List<OrderRequestItems> items
) {
}
