package com.acleda.categoryservice.dto;

public record UpdateRequest(
        String catId,
        String title,
        String description,
        Boolean isActive
) {
}