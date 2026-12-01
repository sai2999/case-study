package com.online_advertisement.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CategoryRequest {


    private Long productId;

    @NotBlank(message = "Product Name is required")
    private String productName;

    @NotBlank(message = "Category Name is required")
    @Size(min = 3, max = 50,
            message = "Category Name should be between 3 and 50 characters")
    private String categoryName;

    @Size(max = 255,
            message = "Description cannot exceed 255 characters")
    private String description;

    public CategoryRequest() {
    }

    public CategoryRequest(
                         Long productId,
                           String productName,
                           String categoryName,
                           String description) {
        this.productId = productId;
        this.productName = productName;
        this.categoryName = categoryName;
        this.description = description;
    }

    

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}