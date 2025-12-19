package com.acleda.productservice.dto;

import java.math.BigDecimal;

public record ProductRequest(
        String proId,
        String name,
        String description,
        BigDecimal price,
        Integer stock,
        String catId,
        Boolean isInStock
) {
}
