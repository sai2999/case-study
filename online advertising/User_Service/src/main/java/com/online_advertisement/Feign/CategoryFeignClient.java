package com.online_advertisement.Feign;


import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.online_advertisement.DTO.ApiResponse;
import com.online_advertisement.DTO.CategoryRequest;
import com.online_advertisement.DTO.CategoryResponse;

@FeignClient(
        name = "category-service",
        url = "http://localhost:8081")
public interface CategoryFeignClient {

    @PostMapping("/api/categories")
    ApiResponse<CategoryResponse> addCategory(
            @RequestBody CategoryRequest request);

    @GetMapping("/api/categories")
    ApiResponse<List<CategoryResponse>> getAllCategories();

    @PutMapping("/api/categories/{categoryId}")
    ApiResponse<CategoryResponse> updateCategory(
            @PathVariable Long categoryId,
            @RequestBody CategoryRequest request);

    @DeleteMapping("/api/categories/{categoryId}")
    ApiResponse<String> deleteCategory(
            @PathVariable Long categoryId);
}