package com.online_advertisement.Service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.online_advertisement.DTO.AdvertisementResponse;
import com.online_advertisement.DTO.CategoryRequest;
import com.online_advertisement.DTO.CategoryResponse;
import com.online_advertisement.DTO.UserResponse;
import com.online_advertisement.Entity.user;
import com.online_advertisement.Exception.ResourceNotFoundException;
import com.online_advertisement.Feign.AdvertisementFeignClient;
import com.online_advertisement.Feign.CategoryFeignClient;
import com.online_advertisement.Repository.UserRepository;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class AdminService {

    private final UserRepository userRepository;
    
    private final AdvertisementFeignClient advertisementFeignClient;
    
    private final CategoryFeignClient categoryFeignClient;

    
    public AdminService(UserRepository userRepository, AdvertisementFeignClient advertisementFeignClient,
            CategoryFeignClient categoryFeignClient) {

    	this.userRepository=userRepository;
        this.advertisementFeignClient = advertisementFeignClient;
        this.categoryFeignClient = categoryFeignClient;

    	
    }
    
    private static final Logger log =
            LoggerFactory.getLogger(AuthService.class);
    
    
    

    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToUserResponse)
                .toList();
    }

    public void deleteUser(Long id) {

        user user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User Not Found"));

        userRepository.delete(user);

        log.info("User Deleted Successfully");
    }
    
    
    private UserResponse mapToUserResponse(user user) {

        UserResponse response = new UserResponse();

        response.setUserId(user.getUserId());
        response.setUserName(user.getUserName());
        response.setEmail(user.getEmail());

        response.setRole(
                user.getRole() != null
                        ? user.getRole().name()
                        : null);

        response.setContactNo(user.getContactNo());
        response.setAddress(user.getAddress());

        return response;
    }

   /* private UserResponse mapToUserResponse(
            user user){

        UserResponse response =
                new UserResponse();

        response.setUserId(user.getUserId());
        response.setUserName(user.getUserName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole().name());
        response.setContactNo(user.getContactNo());
        response.setAddress(user.getAddress());

        return response;
    }*/
    
    public user getUserById(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id : " + id));
    }
    
    
 // Delete Advertisement
    public void deleteAd(Long adId) {

        log.info("Deleting advertisement with id : {}", adId);

        advertisementFeignClient.deleteAd(adId);

        log.info("Advertisement deleted successfully");
    }

    // Approve Advertisement
    public AdvertisementResponse approveAd(Long adId) {

        log.info("Approving advertisement with id : {}", adId);

        AdvertisementResponse response =
                advertisementFeignClient
                        .approveAd(adId)
                        .getData();

        log.info("Advertisement approved successfully");

        return response;
    }

    // Reject Advertisement
    public AdvertisementResponse rejectAd(Long adId) {

        log.info("Rejecting advertisement with id : {}", adId);

        AdvertisementResponse response =
                advertisementFeignClient
                        .rejectAd(adId)
                        .getData();

        log.info("Advertisement rejected successfully");

        return response;
    }

    // Get Advertisements By User Id
    public List<AdvertisementResponse>
    getAdvertisementsByUserId(Long userId) {

        log.info("Fetching advertisements for user id : {}",
                userId);

        List<AdvertisementResponse> advertisements =
                advertisementFeignClient
                        .getAdvertisementsByUserId(userId)
                        .getData();

        log.info("Successfully fetched {} advertisements",
                advertisements.size());

        return advertisements;
    }

   // category operations
    
    
 // Add Category
    public CategoryResponse addCategory(
            CategoryRequest request) {

        log.info("Creating category : {}",
                request.getCategoryName());

        CategoryResponse response =
                categoryFeignClient.addCategory(request)
                        .getData();

        log.info("Category created successfully with id : {}",
                response.getCategoryId());

        return response;
    }
    
 // Get All Categories
    public List<CategoryResponse> getAllCategories() {

        log.info("Fetching all categories");

        List<CategoryResponse> responses =
                categoryFeignClient
                        .getAllCategories()
                        .getData();

        log.info("Successfully fetched {} categories",
                responses.size());

        return responses;
    }
    
    
 // Update Category
    public CategoryResponse updateCategory(
            Long categoryId,
            CategoryRequest request) {

        log.info("Updating category with id : {}",
                categoryId);

        CategoryResponse response =
                categoryFeignClient
                        .updateCategory(
                                categoryId,
                                request)
                        .getData();

        log.info("Category updated successfully with id : {}",
                categoryId);

        return response;
    }
    
    
 // Delete Category
    public void deleteCategory(Long categoryId) {

        log.info("Deleting category with id : {}",
                categoryId);

        categoryFeignClient.deleteCategory(categoryId);

        log.info("Category deleted successfully with id : {}",
                categoryId);
    }
    
    
    
}