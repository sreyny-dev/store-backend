package com.acleda.productservice.service;

import com.acleda.productservice.domain.Product;
import com.acleda.productservice.dto.CategoryDTO;
import com.acleda.productservice.dto.ProductRequest;
import com.acleda.productservice.dto.ProductResponse;
import com.acleda.productservice.dto.UpdateRequest;
import com.acleda.productservice.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final String CATEGORY_URL = "http://localhost:8080/api/v1/category/find-by-id/";
    private final RestTemplate restTemplate = new RestTemplate();
    private final CategoryClient categoryClient;
    @Override
    public void createProduct(ProductRequest productRequest) {

        CategoryDTO validatedCategory = categoryClient.validateCategory(productRequest.catId());
        if(validatedCategory==null){
            throw new RuntimeException("Category not found with id: "
                    + productRequest.catId());
        }
        //extract only the catId of the response from Category(catId=C...)
        String category = validatedCategory.getCatId();

        Product product = new Product();
        product.setProId(productRequest.proId());
        product.setName(productRequest.name());
        product.setDescription(productRequest.description());
        product.setPrice(productRequest.price());
        product.setCatId(category);
        product.setStock(productRequest.stock());
        product.setIsInStock(productRequest.isInStock());
        product.setCreatedAt(LocalDateTime.now());
        productRepository.save(product);
    }

    @Override
    public ProductResponse findProductById(String catId) {

        Product product=productRepository.findById(catId)
                .orElseThrow();

        ProductResponse productResponse = new ProductResponse(
                product.getProId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCatId(),
                product.getStock(),
                product.getIsInStock(),
                product.getCreatedAt()
        );

        return productResponse;
    }

    @Override
    public void updateProduct(UpdateRequest updateRequest) {
        CategoryDTO categoryDTO = categoryClient.validateCategory(updateRequest.catId());
        if(categoryDTO==null){
            throw new RuntimeException("Category no found:" + updateRequest.catId());
        }

        String catId = categoryDTO.getCatId();

        Product product = productRepository.findById(updateRequest.proId())
                .orElseThrow();
        product.setProId(updateRequest.proId());
        product.setName(updateRequest.name());
        product.setDescription(updateRequest.description());
        product.setPrice(updateRequest.price());
        product.setCatId(catId);
        product.setStock(updateRequest.stock());
        product.setIsInStock(updateRequest.isInStock());
        product.setCreatedAt(LocalDateTime.now());
        productRepository.save(product);
    }

    @Override
    public void deleteProductById(String proId) {
        Product product=productRepository.findById(proId)
                .orElseThrow();
        productRepository.delete(product);
    }

    @Override
    public List<ProductResponse> findAll() {
        List<Product> categoryList = productRepository.findAll();

        List<ProductResponse> productResponseList = categoryList
                .stream()
                .map(product -> new ProductResponse(
                        product.getProId(),
                        product.getName(),
                        product.getDescription(),
                        product.getPrice(),
                        product.getCatId(),
                        product.getStock(),
                        product.getIsInStock(),
                        product.getCreatedAt()))
                .toList();

        return productResponseList;
    }

    //For RestTemplate
    public String validateCategory(String catId){
        String requestPath= CATEGORY_URL+catId;
        System.out.println(requestPath);
        CategoryDTO validatedCategory = restTemplate.getForObject(requestPath, CategoryDTO.class);
        if(validatedCategory == null){
            throw new RuntimeException("Category not found: " + catId);
        }
        return  validatedCategory.getCatId();
    }
}
