package com.acleda.productservice.service;

import com.acleda.productservice.dto.ProductRequest;
import com.acleda.productservice.dto.ProductResponse;
import com.acleda.productservice.dto.UpdateRequest;
import org.springframework.stereotype.Service;

@Service
public interface ProductService {

    void createProduct(ProductRequest productRequest);
    ProductResponse findProductById(String catId);
    void updateProduct(UpdateRequest updateRequest);
    void deleteProduct(String proId);
}
