package com.online_advertisement.user.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;



import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.online_advertisement.DTO.AdvertisementRequest;
import com.online_advertisement.DTO.AdvertisementResponse;
import com.online_advertisement.DTO.ApiResponse;
import com.online_advertisement.DTO.MessageRequest;
import com.online_advertisement.DTO.MessageResponse;
import com.online_advertisement.DTO.RegisterRequest;
import com.online_advertisement.DTO.UserResponse;
import com.online_advertisement.Security.JwtAuthenticationFilter;
import com.online_advertisement.Security.JwtService;
import com.online_advertisement.Service.UserService;
import com.online_advertisement.controller.UserController;



import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;

import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;


@WebMvcTest(UserController.class)
@WithMockUser
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private UserService userService;

    @MockBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @MockBean
    private JwtService jwtService;
    
    
    @Test
    void testGetUser() throws Exception {

        UserResponse user = new UserResponse();
        user.setUserId(1L);

        when(userService.getUserById(1L))
                .thenReturn(user);

        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testUpdateUser() throws Exception {

        RegisterRequest request = new RegisterRequest();
        request.setUserName("Sahitya");

        UserResponse response = new UserResponse();

        when(userService.updateUser(any(Long.class),
                any(RegisterRequest.class)))
                .thenReturn(response);

        mockMvc.perform(
                put("/api/users/1")
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

   /* @Test
    void testPostAdvertisement() throws Exception {

        AdvertisementResponse advertisementResponse =
                new AdvertisementResponse();
        advertisementResponse.setAdId(1L);
        advertisementResponse.setAdTitle("Mobile Sale");

        ApiResponse<AdvertisementResponse> response =
                new ApiResponse<>(
                        200,
                        "Advertisement posted successfully",
                        advertisementResponse);

        MockMultipartFile image =
                new MockMultipartFile(
                        "image",
                        "mobile.jpg",
                        MediaType.IMAGE_JPEG_VALUE,
                        "test-image".getBytes());

        when(userService.postAd(
                any(AdvertisementRequest.class),
                any(MultipartFile.class)))
                .thenReturn(response);

        mockMvc.perform(
                        multipart("/api/users/ads")
                                .file(image)
                                .param("adTitle", "Mobile Sale")
                                .param("userId", "1")
                                .param("userName", "Sahitya")
                                .param("categoryId", "101")
                                .param("categoryName", "Electronics")
                                .param("productName", "Samsung S24")
                                .param("description", "Brand New Mobile")
                                .param("price", "50000")
                                .with(csrf()))
                .andExpect(status().isOk());

        verify(userService, times(1))
                .postAd(
                        any(AdvertisementRequest.class),
                        any(MultipartFile.class));
    }*/
   
    @Test
    void testGetAllAdvertisements()
            throws Exception {

        ApiResponse<List<AdvertisementResponse>> response =
                new ApiResponse<>();

        when(userService.getAllAdvertisements())
                .thenReturn(response);

        mockMvc.perform(get("/api/users/ads"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAdvertisementById()
            throws Exception {

        ApiResponse<AdvertisementResponse> response =
                new ApiResponse<>();

        when(userService.getAdvertisementById(1L))
                .thenReturn(response);

        mockMvc.perform(get("/api/users/ads/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteAdvertisement() throws Exception {

        doNothing().when(userService)
                .deleteAdvertisement(1L);

        mockMvc.perform(
                delete("/api/users/ads/1")
                        .with(csrf()))
                .andExpect(status().isOk());
    }

    @Test
    void testSearchAdvertisement()
            throws Exception {

        ApiResponse<List<AdvertisementResponse>> response =
                new ApiResponse<>();

        when(userService.searchAdvertisement("mobile"))
                .thenReturn(response);

        mockMvc.perform(
                get("/api/users/ads/search/mobile"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAdvertisementsByUserId()
            throws Exception {

        ApiResponse<List<AdvertisementResponse>> response =
                new ApiResponse<>();

        when(userService
                .getAdvertisementsByUserId(1L))
                .thenReturn(response);

        mockMvc.perform(
                get("/api/users/1/ads"))
                .andExpect(status().isOk());
    }

    @Test
    void testSendMessageToSeller()
            throws Exception {

        MessageRequest request =
                new MessageRequest();

        ApiResponse<MessageResponse> response =
                new ApiResponse<>();

        when(userService.sendMessageToSeller(
                any(MessageRequest.class)))
                .thenReturn(response);

        mockMvc.perform(
                post("/api/users/messages/send-to-seller")
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    void testSendMessageToBuyer()
            throws Exception {

        MessageRequest request =
                new MessageRequest();

        ApiResponse<MessageResponse> response =
                new ApiResponse<>();

        when(userService.sendMessageToBuyer(
                any(MessageRequest.class)))
                .thenReturn(response);

        mockMvc.perform(
                post("/api/users/messages/send-to-buyer")
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAllMessages()
            throws Exception {

        ApiResponse<List<MessageResponse>> response =
                new ApiResponse<>();

        when(userService.getAllMessages())
                .thenReturn(response);

        mockMvc.perform(
                get("/api/users/messages"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetMessagesByChatId()
            throws Exception {

        ApiResponse<List<MessageResponse>> response =
                new ApiResponse<>();

        when(userService.getMessagesByProductId(1002L))
                .thenReturn(response);

        mockMvc.perform(
                get("/api/users/messages/chat/1002"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetMessagesByBuyer()
            throws Exception {

        ApiResponse<List<MessageResponse>> response =
                new ApiResponse<>();

        when(userService.getMessagesByBuyer(1L))
                .thenReturn(response);

        mockMvc.perform(
                get("/api/users/messages/buyer/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetMessagesBySeller()
            throws Exception {

        ApiResponse<List<MessageResponse>> response =
                new ApiResponse<>();

        when(userService.getMessagesBySeller(2L))
                .thenReturn(response);

        mockMvc.perform(
                get("/api/users/messages/seller/2"))
                .andExpect(status().isOk());
    }

    @Test
    void testEditMessage()
            throws Exception {

        MessageRequest request =
                new MessageRequest();

        request.setMessage("Updated");

        ApiResponse<MessageResponse> response =
                new ApiResponse<>();

        when(userService.editMessage(
                any(Long.class),
                any(MessageRequest.class)))
                .thenReturn(response);

        mockMvc.perform(
                put("/api/users/messages/1")
                        .with(csrf())
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteMessage()
            throws Exception {

        ApiResponse<String> response =
                new ApiResponse<>();

        when(userService.deleteMessage(1L))
                .thenReturn(response);

        mockMvc.perform(
                delete("/api/users/messages/1")
                        .with(csrf()))
                .andExpect(status().isOk());
    }
}