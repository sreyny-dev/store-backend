package com.acleda.productservice.controller;

import com.acleda.productservice.dto.ProductRequest;
import com.acleda.productservice.dto.ProductResponse;
import com.acleda.productservice.dto.UpdateRequest;
import com.acleda.productservice.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/product")
public class ProductController {
    private final ProductService productService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/create")
    void createProduct(@RequestBody ProductRequest productRequest) {
        productService.createProduct(productRequest);
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/find-by-id/{proId}")
    ProductResponse createProduct(@PathVariable String proId) {
        return productService.findProductById(proId);
    }

    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/update")
    void updateProduct(@RequestBody UpdateRequest updateRequest) {
        productService.updateProduct(updateRequest);
    }

    @ResponseStatus(HttpStatus.OK)
    @DeleteMapping("/delete/{proId}")
    void deleteProduct(@PathVariable String proId) {
        productService.deleteProductById(proId);
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/find-all")
    List<ProductResponse> findAll() {
        return productService.findAll();
    }


}
