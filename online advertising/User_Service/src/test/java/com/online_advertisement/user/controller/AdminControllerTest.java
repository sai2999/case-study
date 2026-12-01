package com.online_advertisement.user.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.online_advertisement.DTO.AdvertisementResponse;
import com.online_advertisement.DTO.CategoryRequest;
import com.online_advertisement.DTO.CategoryResponse;
import com.online_advertisement.DTO.UserResponse;
import com.online_advertisement.Security.JwtAuthenticationFilter;
import com.online_advertisement.Security.JwtService;
import com.online_advertisement.Service.AdminService;
import com.online_advertisement.controller.AdminController;

@WebMvcTest(AdminController.class)
@WithMockUser(username = "admin", roles = "ADMIN")
class AdminControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AdminService adminService;

    @MockBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @MockBean
    private JwtService jwtService;

    @Test
    void testGetUserById() throws Exception {

        com.online_advertisement.Entity.user user =
                new com.online_advertisement.Entity.user();

        when(adminService.getUserById(1L))
                .thenReturn(user);

        mockMvc.perform(get("/api/admin/users/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAllUsers() throws Exception {

        UserResponse userResponse = new UserResponse();

        when(adminService.getAllUsers())
                .thenReturn(List.of(userResponse));

        mockMvc.perform(get("/api/admin/users"))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteUser() throws Exception {

        doNothing().when(adminService).deleteUser(1L);

        mockMvc.perform(delete("/api/admin/users/1")
                .with(csrf()))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteAdvertisement() throws Exception {

        doNothing().when(adminService).deleteAd(1L);

        mockMvc.perform(delete("/api/admin/1")
                .with(csrf()))
                .andExpect(status().isOk());
    }

    @Test
    void testApproveAdvertisement() throws Exception {

        AdvertisementResponse response =
                new AdvertisementResponse();

        when(adminService.approveAd(1L))
                .thenReturn(response);

        mockMvc.perform(put("/api/admin/1/approve")
                .with(csrf()))
                .andExpect(status().isOk());
    }

    @Test
    void testRejectAdvertisement() throws Exception {

        AdvertisementResponse response =
                new AdvertisementResponse();

        when(adminService.rejectAd(1L))
                .thenReturn(response);

        mockMvc.perform(put("/api/admin/1/reject")
                .with(csrf()))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAdvertisementsByUserId() throws Exception {

        AdvertisementResponse response =
                new AdvertisementResponse();

        when(adminService.getAdvertisementsByUserId(1L))
                .thenReturn(List.of(response));

        mockMvc.perform(get("/api/admin/ads/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testAddCategory() throws Exception {

        CategoryRequest request =
                new CategoryRequest();

        request.setCategoryName("Electronics");
        request.setDescription("Electronic Products");

        CategoryResponse response =
                new CategoryResponse();

        response.setCategoryId(1L);

        when(adminService.addCategory(any(CategoryRequest.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/admin/categories")
                .with(csrf())
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    void testUpdateCategory() throws Exception {

        CategoryRequest request =
                new CategoryRequest();

        request.setCategoryName("Electronics");
        request.setDescription("Updated Description");

        CategoryResponse response =
                new CategoryResponse();

        response.setCategoryId(1L);

        when(adminService.updateCategory(any(Long.class),
                any(CategoryRequest.class)))
                .thenReturn(response);

        mockMvc.perform(put("/api/admin/categories/1")
                .with(csrf())
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAllCategories() throws Exception {

        CategoryResponse response =
                new CategoryResponse();

        when(adminService.getAllCategories())
                .thenReturn(List.of(response));

        mockMvc.perform(get("/api/admin/categories"))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteCategory() throws Exception {

        doNothing().when(adminService)
                .deleteCategory(1L);

        mockMvc.perform(delete("/api/admin/categories/1")
                .with(csrf()))
                .andExpect(status().isOk());
    }
}