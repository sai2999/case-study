package com.online_advertisement.user.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.online_advertisement.DTO.AuthResponse;
import com.online_advertisement.DTO.LoginRequest;
import com.online_advertisement.DTO.RegisterRequest;
import com.online_advertisement.Service.AuthService;
import com.online_advertisement.controller.AuthController;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(AuthController.class)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AuthService authService;

   /* @Test
    void testRegister() throws Exception {

        RegisterRequest request = new RegisterRequest();

        request.setUserName("Sahitya");
        request.setEmail("sahitya@gmail.com");
        request.setPassword("Password@123");
        request.setAddress("Hyderabad");
        request.setContactNo("9876543210");

        AuthResponse authResponse = new AuthResponse();
        
        when(authService.register(
                any(RegisterRequest.class)))
                .thenReturn(authResponse);

        mockMvc.perform(
                post("/api/auth/register")
                        .with(csrf())
                        .contentType("application/json")
                        .content(
                                objectMapper.writeValueAsString(request)
                        ))
                .andExpect(status().isCreated());
    }

    @Test
    void testLogin() throws Exception {

        LoginRequest request = new LoginRequest();

        request.setEmail("sahitya@gmail.com");
        request.setPassword("Password@123");

        AuthResponse authResponse = new AuthResponse();

        when(authService.login(
                any(LoginRequest.class)))
                .thenReturn(authResponse);

        mockMvc.perform(
                post("/api/auth/login")
                        .with(csrf())
                        .contentType("application/json")
                        .content(
                                objectMapper.writeValueAsString(request)
                        ))
                .andExpect(status().isOk());
    }*/
}