package com.online_advertisement.DTO;


public class CategoryResponse {

    private Long categoryId;

    private Long productId;

    private String productName;

    private String categoryName;

    private String description;

    // Default Constructor
    public CategoryResponse() {
    }

    // Parameterized Constructor
    public CategoryResponse(Long categoryId,
                            Long productId,
                            String productName,
                            String categoryName,
                            String description) {
        this.categoryId = categoryId;
        this.productId = productId;
        this.productName = productName;
        this.categoryName = categoryName;
        this.description = description;
    }

    // Getters and Setters

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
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