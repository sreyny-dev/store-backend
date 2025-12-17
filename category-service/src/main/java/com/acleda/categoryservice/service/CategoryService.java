package com.acleda.categoryservice.service;

import com.acleda.categoryservice.dto.CategoryResponse;
import com.acleda.categoryservice.dto.CreateCategoryRequest;
import com.acleda.categoryservice.dto.UpdateRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CategoryService {
    void createCategory(CreateCategoryRequest createCategoryRequest );
    List<CategoryResponse> findAll();
    CategoryResponse findById(String catId);
    CategoryResponse updateCategory(UpdateRequest updateRequest);
    CategoryResponse deleteCategory(String catId);

}
