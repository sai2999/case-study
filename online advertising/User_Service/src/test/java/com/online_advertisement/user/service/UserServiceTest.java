package com.online_advertisement.user.service;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import com.online_advertisement.DTO.*;
import com.online_advertisement.Entity.Role;
import com.online_advertisement.Entity.user;
import com.online_advertisement.Exception.MessageNotFoundException;
import com.online_advertisement.Feign.AdvertisementFeignClient;
import com.online_advertisement.Feign.MessageFeignClient;
import com.online_advertisement.Repository.UserRepository;
import com.online_advertisement.Service.UserService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;



import org.springframework.web.multipart.MultipartFile;

import com.online_advertisement.DTO.AdvertisementRequest;
import com.online_advertisement.DTO.AdvertisementResponse;
import com.online_advertisement.DTO.ApiResponse;



@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private AdvertisementFeignClient advertisementFeignClient;

    @Mock
    private MessageFeignClient messageFeignClient;

    @InjectMocks
    private UserService userService;

    @Test
    void testGetUserById() {

        user user = new user();
        user.setUserId(1L);
        user.setUserName("Sahitya");
        user.setEmail("test@gmail.com");
        user.setRole(Role.ROLE_USER);

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        UserResponse response =
                userService.getUserById(1L);

        assertNotNull(response);
        assertEquals("Sahitya",
                response.getUserName());
    }

    @Test
    void testGetAllUsers() {

        user user = new user();
        user.setUserId(1L);
        user.setUserName("Sahitya");
        user.setRole(Role.ROLE_USER);

        when(userRepository.findAll())
                .thenReturn(List.of(user));

        List<UserResponse> response =
                userService.getAllUsers();

        assertEquals(1,
                response.size());
    }


    @Test
    void testUpdateUser() {

        user existingUser = new user();

        existingUser.setUserId(1L);
        existingUser.setUserName("Old");
        existingUser.setEmail("old@gmail.com");
        existingUser.setContactNo("9876543210");
        existingUser.setAddress("Bangalore");
        existingUser.setRole(Role.ROLE_USER);

        RegisterRequest request =
                new RegisterRequest();

        request.setUserName("New");
        request.setContactNo("9999999999");
        request.setAddress("Hyderabad");

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(existingUser));

        when(userRepository.save(any(user.class)))
                .thenReturn(existingUser);

        UserResponse response =
                userService.updateUser(
                        1L,
                        request);

        assertNotNull(response);
        assertEquals(1L, response.getUserId());
        assertEquals("New", response.getUserName());
    }
    
    
    @Test
    void postAd_ShouldReturnAdvertisementResponse() {

        AdvertisementRequest request = new AdvertisementRequest();

        request.setAdTitle("Mobile Sale");
        request.setUserId(1L);
        request.setUserName("Sahitya");

        request.setCategoryId(101L);
        request.setCategoryName("Electronics");

        request.setProductName("Samsung S24");
        request.setDescription("Brand New Mobile");
        request.setPrice(50000.0);

        MultipartFile image = org.mockito.Mockito.mock(
                MultipartFile.class);

        AdvertisementResponse advertisementResponse =
                new AdvertisementResponse();

        advertisementResponse.setAdId(1L);
        advertisementResponse.setAdTitle("Mobile Sale");
        advertisementResponse.setProductName("Samsung S24");

        ApiResponse<AdvertisementResponse> expectedResponse =
                new ApiResponse<>(
                        201,
                        "Advertisement posted successfully",
                        advertisementResponse
                );

        when(advertisementFeignClient.postAd(
                request.getAdTitle(),
                request.getUserId(),
                request.getUserName(),
                request.getCategoryId(),
                request.getCategoryName(),
                request.getProductName(),
                request.getDescription(),
                request.getPrice(),
                image))
                .thenReturn(expectedResponse);

        ApiResponse<AdvertisementResponse> actualResponse =
                userService.postAd(request, image);

        assertNotNull(actualResponse);

        assertEquals(
                "Advertisement posted successfully",
                actualResponse.getMessage());

        assertEquals(
                "Mobile Sale",
                actualResponse.getData().getAdTitle());

        assertEquals(
                "Samsung S24",
                actualResponse.getData().getProductName());

        verify(advertisementFeignClient, times(1))
                .postAd(
                        request.getAdTitle(),
                        request.getUserId(),
                        request.getUserName(),
                        request.getCategoryId(),
                        request.getCategoryName(),
                        request.getProductName(),
                        request.getDescription(),
                        request.getPrice(),
                        image);
    }
    
    
    

    @Test
    void testGetAdvertisementById() {

        ApiResponse<AdvertisementResponse>
                response =
                new ApiResponse<>();

        when(advertisementFeignClient
                .viewAd(1L))
                .thenReturn(response);

        assertNotNull(
                userService.getAdvertisementById(1L));
    }

    @Test
    void testDeleteAdvertisement() {

        ApiResponse<String> apiResponse =
                new ApiResponse<>(
                        200,
                        "Advertisement deleted successfully",
                        null);

        when(advertisementFeignClient.deleteAd(1L))
                .thenReturn(apiResponse);

        userService.deleteAdvertisement(1L);

        verify(advertisementFeignClient,
                times(1))
                .deleteAd(1L);
    }

    @Test
    void testGetAdvertisementsByUserId() {

        ApiResponse<List<AdvertisementResponse>>
                response =
                new ApiResponse<>();

        when(advertisementFeignClient
                .getAdvertisementsByUserId(1L))
                .thenReturn(response);

        assertNotNull(
                userService
                .getAdvertisementsByUserId(1L));
    }

    @Test
    void testSendMessageToSeller() {

        MessageRequest request =
                new MessageRequest();

        request.setBuyerId(1L);
        request.setSellerId(2L);
        request.setChatId(1001L);
        request.setMessage("Hello");

        ApiResponse<MessageResponse>
                response =
                new ApiResponse<>();

        when(messageFeignClient
                .sendMessageToSeller(request))
                .thenReturn(response);

        assertNotNull(
                userService
                .sendMessageToSeller(request));
    }

    @Test
    void testSendMessageToBuyer() {

        MessageRequest request =
                new MessageRequest();

        request.setBuyerId(1L);
        request.setSellerId(2L);
        request.setChatId(1001L);
        request.setMessage("Hello");

        ApiResponse<MessageResponse>
                response =
                new ApiResponse<>();

        when(messageFeignClient
                .sendMessageToBuyer(request))
                .thenReturn(response);

        assertNotNull(
                userService
                .sendMessageToBuyer(request));
    }

    @Test
    void testGetMessagesByBuyer() {

        ApiResponse<List<MessageResponse>>
                response =
                new ApiResponse<>();

        when(messageFeignClient
                .getMessagesByBuyer(1L))
                .thenReturn(response);

        assertNotNull(
                userService
                .getMessagesByBuyer(1L));
    }

    @Test
    void testGetMessagesBySeller() {

        ApiResponse<List<MessageResponse>>
                response =
                new ApiResponse<>();

        when(messageFeignClient
                .getMessagesBySeller(2L))
                .thenReturn(response);

        assertNotNull(
                userService
                .getMessagesBySeller(2L));
    }

    @Test
    void testEditMessage() {

        MessageRequest request =
                new MessageRequest();

        request.setMessage("Updated Message");

        ApiResponse<MessageResponse>
                response =
                new ApiResponse<>();

        when(messageFeignClient
                .editMessage(1L, request))
                .thenReturn(response);

        assertNotNull(
                userService
                .editMessage(
                        1L,
                        request));
    }

    @Test
    void testDeleteMessage() {

        ApiResponse<String>
                response =
                new ApiResponse<>();

        when(messageFeignClient
                .deleteMessage(1L))
                .thenReturn(response);

        assertNotNull(
                userService
                .deleteMessage(1L));
    }

    @Test
    void testDeleteMessageInvalidId() {

        assertThrows(
                MessageNotFoundException.class,
                () -> userService.deleteMessage(0L));
    }

    @Test
    void testGetMessagesByBuyerInvalidId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> userService.getMessagesByBuyer(0L));
    }

    @Test
    void testGetMessagesBySellerInvalidId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> userService.getMessagesBySeller(0L));
    }

    @Test
    void testGetMessagesByProductIdInvalidId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> userService.getMessagesByProductId(0L));
    }
}