package com.online_advertisement.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.online_advertisement.DTO.AdvertisementResponse;
import com.online_advertisement.DTO.ApiResponse;
import com.online_advertisement.DTO.CategoryRequest;
import com.online_advertisement.DTO.CategoryResponse;
import com.online_advertisement.DTO.UserResponse;
import com.online_advertisement.Entity.user;
import com.online_advertisement.Service.AdminService;



@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AdminService adminService;
    
    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }
    
    private static final Logger log =
            LoggerFactory.getLogger(AdminController.class);


 // Get User By Id
    @GetMapping("/users/{id}")
    public ResponseEntity<ApiResponse<user>> getUserById(
            @PathVariable Long id) {

        log.info("Received request to fetch user with id : {}", id);

        if (id == null || id <= 0) {

            log.error("Invalid User Id : {}", id);

            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(
                            400,
                            "Invalid User Id",
                            null));
        }

        user userResponse = adminService.getUserById(id);

        log.info("Successfully fetched user with id : {}", id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "User fetched successfully",
                        userResponse));
    }
    
    
 // Get All Users
    @GetMapping("/users")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers() {

        log.info("Received request to fetch all users");

        List<UserResponse> users = adminService.getAllUsers();

        log.info("Successfully fetched {} users", users.size());

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "Users Retrieved Successfully",
                        users));
    }
    
 // Delete User
    @DeleteMapping("/users/{id}")
    public ResponseEntity<ApiResponse<String>> deleteUser(
            @PathVariable Long id) {

        log.info("Received request to delete user with id : {}", id);

        if (id == null || id <= 0) {

            log.error("Invalid User Id : {}", id);

            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(
                            400,
                            "Invalid User Id",
                            null));
        }

        adminService.deleteUser(id);

        log.info("User deleted successfully with id : {}", id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "User Deleted Successfully",
                        null));
    }
        

        // Delete Advertisement
        @DeleteMapping("/{adId}")
        public ResponseEntity<ApiResponse<String>> deleteAd(
                @PathVariable Long adId) {

            log.info("Deleting advertisement with id : {}", adId);

            if (adId == null || adId <= 0) {

                log.error("Invalid advertisement id : {}", adId);

                return ResponseEntity.badRequest()
                        .body(new ApiResponse<>(
                                400,
                                "Invalid Advertisement Id",
                                null));
            }

            adminService.deleteAd(adId);

            log.info("Advertisement deleted successfully");

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            200,
                            "Advertisement deleted successfully",
                            null));
        }

        // Approve Advertisement
        @PutMapping("/{adId}/approve")
        public ResponseEntity<ApiResponse<AdvertisementResponse>>
        approveAd(@PathVariable Long adId) {

            log.info(
                    "Received request to approve advertisement id : {}",
                    adId);

            if (adId == null || adId <= 0) {

                log.error("Invalid advertisement id : {}", adId);

                return ResponseEntity.badRequest()
                        .body(new ApiResponse<>(
                                400,
                                "Invalid Advertisement Id",
                                null));
            }

            AdvertisementResponse response =
                    adminService.approveAd(adId);

            log.info("Advertisement approved successfully");

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            200,
                            "Advertisement approved successfully",
                            response));
        }

        // Reject Advertisement
        @PutMapping("/{adId}/reject")
        public ResponseEntity<ApiResponse<AdvertisementResponse>>
        rejectAd(@PathVariable Long adId) {

            log.info(
                    "Received request to reject advertisement id : {}",
                    adId);

            if (adId == null || adId <= 0) {

                log.error("Invalid advertisement id : {}", adId);

                return ResponseEntity.badRequest()
                        .body(new ApiResponse<>(
                                400,
                                "Invalid Advertisement Id",
                                null));
            }

            AdvertisementResponse response =
                    adminService.rejectAd(adId);

            log.info("Advertisement rejected successfully");

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            200,
                            "Advertisement rejected successfully",
                            response));
        }

        // Get Advertisements By User Id
        @GetMapping("/ads/{userId}")
        public ResponseEntity<ApiResponse<List<AdvertisementResponse>>>
        getAdvertisementsByUserId(
                @PathVariable Long userId) {

            log.info(
                    "Fetching advertisements for user id : {}",
                    userId);

            if (userId == null || userId <= 0) {

                log.error("Invalid user id : {}", userId);

                return ResponseEntity.badRequest()
                        .body(new ApiResponse<>(
                                400,
                                "Invalid User Id",
                                null));
            }

            List<AdvertisementResponse> responses =
                    adminService
                            .getAdvertisementsByUserId(userId);

            log.info(
                    "Successfully fetched {} advertisements for user id : {}",
                    responses.size(),
                    userId);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            200,
                            "Advertisements fetched successfully",
                            responses));
        }
        
        
        //Category data
        
        // add Category
        @PostMapping("/categories")
        public ResponseEntity<ApiResponse<CategoryResponse>>
        addCategory(
                @RequestBody CategoryRequest request) {

            log.info(
                    "Received request to create category : {}",
                    request.getCategoryName());

            CategoryResponse response =
                    adminService.addCategory(request);

            log.info(
                    "Category created successfully with id : {}",
                    response.getCategoryId());

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            201,
                            "Category Created Successfully",
                            response));
        }
        
        
        //Update Category
        
        @PutMapping("/categories/{categoryId}")
        public ResponseEntity<ApiResponse<CategoryResponse>>
        updateCategory(
                @PathVariable Long categoryId,
                @RequestBody CategoryRequest request) {

            log.info(
                    "Received request to update category with id : {}",
                    categoryId);

            CategoryResponse response =
                    adminService.updateCategory(
                            categoryId,
                            request);

            log.info(
                    "Category updated successfully with id : {}",
                    categoryId);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            200,
                            "Category Updated Successfully",
                            response));
        }
        
        
        //Get all categories
        @GetMapping("/categories")
        public ResponseEntity<ApiResponse<List<CategoryResponse>>>
        getAllCategories() {

            log.info(
                    "Received request to fetch all categories");

            List<CategoryResponse> responses =
                    adminService.getAllCategories();

            log.info(
                    "Successfully fetched {} categories",
                    responses.size());

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            200,
                            "Categories fetched successfully",
                            responses));
        }
        
        
        //Delete Category
        
        @DeleteMapping("/categories/{categoryId}")
        public ResponseEntity<ApiResponse<String>>
        deleteCategory(
                @PathVariable Long categoryId) {

            log.info(
                    "Received request to delete category with id : {}",
                    categoryId);

            adminService.deleteCategory(categoryId);

            log.info(
                    "Category deleted successfully with id : {}",
                    categoryId);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            200,
                            "Category Deleted Successfully",
                            null));
        }
 }