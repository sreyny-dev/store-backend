package com.acleda.categoryservice.dto;


public record CreateCategoryRequest(
    String catId,
    String title,
    String description,
    Boolean isActive
) {
}
