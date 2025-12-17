package com.acleda.productservice.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
public class CategoryDTO {
    @JsonIgnoreProperties(ignoreUnknown = true)
    private String catId;
}
