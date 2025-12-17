package com.acleda.categoryservice.service;

import com.acleda.categoryservice.domain.Category;
import com.acleda.categoryservice.dto.CategoryResponse;
import com.acleda.categoryservice.dto.CreateCategoryRequest;
import com.acleda.categoryservice.dto.UpdateRequest;
import com.acleda.categoryservice.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@AllArgsConstructor
@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public void createCategory(CreateCategoryRequest createCategoryRequest) {
        Category category = new Category();
        category.setCatId(createCategoryRequest.catId());
        category.setTitle(createCategoryRequest.title());
        category.setDescription(createCategoryRequest.description());
        category.setIsActive(createCategoryRequest.isActive());
        categoryRepository.save(category);
    }

    @Override
    public List<CategoryResponse> findAll() {

        List<Category> categoryList = categoryRepository.findAll();

        List<CategoryResponse> categoryResponsesList = categoryList
                .stream()
                .map(category -> new CategoryResponse(
                        category.getCatId(),
                        category.getTitle(),
                        category.getDescription(),
                        category.getIsActive()))
                .toList();

        return categoryResponsesList;
    }

    @Override
    public CategoryResponse findById(String catId) {
        Category category=categoryRepository.findById(catId)
                .orElseThrow(()-> new RuntimeException("Category not found" + catId));
        CategoryResponse categoryResponse=new CategoryResponse(
                category.getCatId(),
                category.getTitle(),
                category.getDescription(),
                category.getIsActive()
        );
        return categoryResponse;
    }

    @Override
    public CategoryResponse updateCategory(UpdateRequest updateRequest) {

        if(!categoryRepository.existsById(updateRequest.catId())){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "category does not exist!");
        }

        Category category = categoryRepository.findById(updateRequest.catId())
                .orElseThrow();

        category.setCatId(updateRequest.catId());
        category.setTitle(updateRequest.title());
        category.setDescription(updateRequest.description());
        category.setIsActive(updateRequest.isActive());
        categoryRepository.save(category);

        CategoryResponse categoryResponse=new CategoryResponse(
                category.getCatId(),
                category.getTitle(),
                category.getDescription(),
                category.getIsActive()
        );

        return categoryResponse;
    }

    @Override
    public CategoryResponse deleteCategory(String catId) {

        Category category = categoryRepository.findById(catId)
                .orElseThrow();

        category.setIsActive(false);

        categoryRepository.save(category);

        CategoryResponse categoryResponse=new CategoryResponse(
                category.getCatId(),
                category.getTitle(),
                category.getDescription(),
                category.getIsActive()
        );

        return categoryResponse;
    }
}
