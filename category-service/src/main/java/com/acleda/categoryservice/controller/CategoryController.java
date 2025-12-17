package com.acleda.categoryservice.controller;

import com.acleda.categoryservice.dto.CategoryResponse;
import com.acleda.categoryservice.dto.CreateCategoryRequest;
import com.acleda.categoryservice.dto.UpdateRequest;
import com.acleda.categoryservice.service.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/category")
public class CategoryController {
    private final CategoryService categoryService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/create")
    void createCategory(@RequestBody CreateCategoryRequest createCategoryRequest){
        categoryService.createCategory(createCategoryRequest);
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/find-all")
    List<CategoryResponse> findAllCategory(){
        return categoryService.findAll();
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/find-by-id/{catId}")
    CategoryResponse findById(@PathVariable String catId){
        return categoryService.findById(catId);
    }

    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/update/{catId}")
    CategoryResponse findById(@RequestBody UpdateRequest updateRequest){
        return categoryService.updateCategory(updateRequest);
    }

    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/delete-by-id/{catId}")
    CategoryResponse deleteCategory(@PathVariable String catId){
        return categoryService.deleteCategory(catId);
    }


}
