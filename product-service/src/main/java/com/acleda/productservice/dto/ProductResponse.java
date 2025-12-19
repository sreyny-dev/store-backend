package com.acleda.productservice.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse(
        String proId,
        String name,
        String description,
        BigDecimal price,
        String catId,
        Integer stock,
        Boolean isInStock,
        LocalDateTime createdAt
) {
}
