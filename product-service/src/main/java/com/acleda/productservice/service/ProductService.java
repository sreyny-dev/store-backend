package com.acleda.productservice.service;

import com.acleda.productservice.dto.ProductRequest;
import com.acleda.productservice.dto.ProductResponse;
import com.acleda.productservice.dto.UpdateRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {

    void createProduct(ProductRequest productRequest);
    ProductResponse findProductById(String catId);
    void updateProduct(UpdateRequest updateRequest);
    void deleteProductById(String proId);
    List<ProductResponse> findAll();
}
