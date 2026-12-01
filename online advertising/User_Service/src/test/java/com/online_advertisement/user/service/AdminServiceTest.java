package com.online_advertisement.user.service;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import com.online_advertisement.DTO.AdvertisementResponse;
import com.online_advertisement.DTO.ApiResponse;
import com.online_advertisement.DTO.CategoryRequest;
import com.online_advertisement.DTO.CategoryResponse;
import com.online_advertisement.DTO.UserResponse;
import com.online_advertisement.Entity.user;
import com.online_advertisement.Feign.AdvertisementFeignClient;
import com.online_advertisement.Feign.CategoryFeignClient;
import com.online_advertisement.Repository.UserRepository;
import com.online_advertisement.Service.AdminService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AdminServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private AdvertisementFeignClient advertisementFeignClient;

    @Mock
    private CategoryFeignClient categoryFeignClient;

    @InjectMocks
    private AdminService adminService;

    private user testUser;

    @BeforeEach
    void setUp() {

        testUser = new user();
        testUser.setUserId(1L);
        testUser.setUserName("Sahitya");
        testUser.setEmail("sahitya@gmail.com");
        testUser.setContactNo("9876543210");
        testUser.setAddress("Bangalore");
    }

    @Test
    void testGetAllUsers() {

        when(userRepository.findAll())
                .thenReturn(Arrays.asList(testUser));

        List<UserResponse> response =
                adminService.getAllUsers();

        assertNotNull(response);
        assertEquals(1, response.size());
        assertEquals("Sahitya",
                response.get(0).getUserName());
    }

    @Test
    void testGetUserById() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(testUser));

        user response =
                adminService.getUserById(1L);

        assertNotNull(response);
        assertEquals(1L,
                response.getUserId());
    }

    @Test
    void testDeleteUser() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(testUser));

        adminService.deleteUser(1L);

        verify(userRepository,
                times(1)).delete(testUser);
    }

    @Test
    void testDeleteAd() {

        ApiResponse<String> apiResponse =
                new ApiResponse<>(
                        200,
                        "Advertisement deleted successfully",
                        null);

        when(advertisementFeignClient.deleteAd(10L))
                .thenReturn(apiResponse);

        adminService.deleteAd(10L);

        verify(advertisementFeignClient,
                times(1))
                .deleteAd(10L);
    }


    @Test
    void testApproveAd() {

        AdvertisementResponse advertisement =
                new AdvertisementResponse();

        advertisement.setAdId(10L);

        ApiResponse<AdvertisementResponse> apiResponse =
                new ApiResponse<>(
                        200,
                        "Approved",
                        advertisement);

        when(advertisementFeignClient
                .approveAd(10L))
                        .thenReturn(apiResponse);

        AdvertisementResponse response =
                adminService.approveAd(10L);

        assertNotNull(response);
        assertEquals(10L,
                response.getAdId());
    }

    @Test
    void testRejectAd() {

        AdvertisementResponse advertisement =
                new AdvertisementResponse();

        advertisement.setAdId(10L);

        ApiResponse<AdvertisementResponse> apiResponse =
                new ApiResponse<>(
                        200,
                        "Rejected",
                        advertisement);

        when(advertisementFeignClient
                .rejectAd(10L))
                        .thenReturn(apiResponse);

        AdvertisementResponse response =
                adminService.rejectAd(10L);

        assertNotNull(response);
        assertEquals(10L,
                response.getAdId());
    }

    @Test
    void testGetAdvertisementsByUserId() {

        AdvertisementResponse ad =
                new AdvertisementResponse();

        ad.setAdId(1L);

        List<AdvertisementResponse> ads =
                Collections.singletonList(ad);

        ApiResponse<List<AdvertisementResponse>>
                apiResponse =
                new ApiResponse<>(
                        200,
                        "Success",
                        ads);

        when(advertisementFeignClient
                .getAdvertisementsByUserId(1L))
                        .thenReturn(apiResponse);

        List<AdvertisementResponse> response =
                adminService.getAdvertisementsByUserId(1L);

        assertEquals(1,
                response.size());
    }

    @Test
    void testAddCategory() {

        CategoryRequest request =
                new CategoryRequest();

        request.setCategoryName("Electronics");

        CategoryResponse category =
                new CategoryResponse();

        category.setCategoryId(1L);

        ApiResponse<CategoryResponse> apiResponse =
                new ApiResponse<>(
                        201,
                        "Created",
                        category);

        when(categoryFeignClient
                .addCategory(request))
                        .thenReturn(apiResponse);

        CategoryResponse response =
                adminService.addCategory(request);

        assertNotNull(response);
        assertEquals(1L,
                response.getCategoryId());
    }

    @Test
    void testGetAllCategories() {

        CategoryResponse category =
                new CategoryResponse();

        category.setCategoryId(1L);

        ApiResponse<List<CategoryResponse>>
                apiResponse =
                new ApiResponse<>(
                        200,
                        "Success",
                        List.of(category));

        when(categoryFeignClient
                .getAllCategories())
                        .thenReturn(apiResponse);

        List<CategoryResponse> response =
                adminService.getAllCategories();

        assertEquals(1,
                response.size());
    }

    @Test
    void testUpdateCategory() {

        CategoryRequest request =
                new CategoryRequest();

        CategoryResponse category =
                new CategoryResponse();

        category.setCategoryId(1L);

        ApiResponse<CategoryResponse> apiResponse =
                new ApiResponse<>(
                        200,
                        "Updated",
                        category);

        when(categoryFeignClient
                .updateCategory(1L, request))
                        .thenReturn(apiResponse);

        CategoryResponse response =
                adminService.updateCategory(
                        1L,
                        request);

        assertEquals(1L,
                response.getCategoryId());
    }

    @Test
    void testDeleteCategory() {

        ApiResponse<String> apiResponse =
                new ApiResponse<>(
                        200,
                        "Category deleted successfully",
                        null);

        when(categoryFeignClient.deleteCategory(1L))
                .thenReturn(apiResponse);

        adminService.deleteCategory(1L);

        verify(categoryFeignClient,
                times(1))
                .deleteCategory(1L);
    }
}