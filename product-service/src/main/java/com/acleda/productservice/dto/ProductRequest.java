package com.acleda.productservice.dto;

import java.math.BigDecimal;

public record ProductRequest(
        String proId,
        String name,
        String description,
        BigDecimal price,
        String catId,
        Boolean isActive
) {
}
