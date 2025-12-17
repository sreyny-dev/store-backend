package com.acleda.categoryservice.dto;

public record CategoryResponse(
        String catId,
        String title,
        String description,
        Boolean isActive
) {
}
