package com.acleda.productservice.service;

import com.acleda.productservice.dto.CategoryDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="category-service", url="http://localhost:8080/api/v1/category/find-by-id")
public interface CategoryClient {

    @GetMapping("/{catId}")
    CategoryDTO validateCategory(@PathVariable String catId);
}
