package com.online_advertisement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.online_advertisement.DTO.AdvertisementRequest;
import com.online_advertisement.DTO.AdvertisementResponse;
import com.online_advertisement.DTO.ApiResponse;
import com.online_advertisement.DTO.MessageRequest;
import com.online_advertisement.DTO.MessageResponse;
import com.online_advertisement.DTO.RegisterRequest;
import com.online_advertisement.DTO.UserResponse;
import com.online_advertisement.Service.UserService;

import jakarta.validation.Valid;


import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    private static final Logger log =
            LoggerFactory.getLogger(UserController.class);

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Get User By Id
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>>
    getUser(@PathVariable Long id) {

        log.info("Received request to fetch user with id: {}", id);

        UserResponse response =
                userService.getUserById(id);

        log.info("User fetched successfully with id: {}", id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "User Found",
                        response));
    }

    // Update User
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>>
    updateUser(
            @PathVariable Long id,
            @Valid @RequestBody RegisterRequest request) {

        log.info("Received request to update user with id: {}", id);

        UserResponse response =
                userService.updateUser(id, request);

        log.info("User updated successfully with id: {}", id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "User Updated Successfully",
                        response));
    }

    @PostMapping(
            value = "/ads",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ApiResponse<AdvertisementResponse>>
    postAdvertisement(

            @RequestParam String adTitle,

            @RequestParam Long userId,

            @RequestParam String userName,

            @RequestParam Long categoryId,

            @RequestParam String categoryName,

            @RequestParam String productName,

            @RequestParam String description,

            @RequestParam Double price,

            @RequestParam MultipartFile image) {

        AdvertisementRequest request =
                new AdvertisementRequest();

        request.setAdTitle(adTitle);
        request.setUserId(userId);
        request.setUserName(userName);
        request.setCategoryId(categoryId);
        request.setCategoryName(categoryName);
        request.setProductName(productName);
        request.setDescription(description);
        request.setPrice(price);

        ApiResponse<AdvertisementResponse> response =
                userService.postAd(request, image);

        return ResponseEntity.ok(response);
    }
    
    
    
    
    // Update Advertisement
    @PutMapping("/ads/{adId}")
    public ResponseEntity<ApiResponse<AdvertisementResponse>>
    updateAdvertisement(
            @PathVariable Long adId,
            @Valid @RequestBody AdvertisementRequest request) {

        log.info("Received request to update advertisement with id: {}", adId);

        ApiResponse<AdvertisementResponse> response =
                userService.updateAdvertisement(adId, request);

        log.info("Advertisement updated successfully with id: {}", adId);

        return ResponseEntity.ok(response);
    }

    // Get All Advertisements
    @GetMapping("/ads")
    public ResponseEntity<ApiResponse<List<AdvertisementResponse>>>
    getAllAdvertisements() {

        log.info("Received request to fetch all advertisements");

        ApiResponse<List<AdvertisementResponse>> responses =
                userService.getAllAdvertisements();

        log.info("Successfully fetched all advertisements");

        return ResponseEntity.ok(responses);
    }

    // Get Advertisement By Id
    @GetMapping("/ads/{adId}")
    public ResponseEntity<ApiResponse<AdvertisementResponse>>
    getAdvertisementById(
            @PathVariable Long adId) {

        log.info("Received request to fetch advertisement with id: {}", adId);

        ApiResponse<AdvertisementResponse> response =
                userService.getAdvertisementById(adId);

        log.info("Advertisement fetched successfully with id: {}", adId);

        return ResponseEntity.ok(response);
    }

    // Delete Advertisement
    @DeleteMapping("/ads/{adId}")
    public ResponseEntity<String>
    deleteAdvertisement(
            @PathVariable Long adId) {

        log.info("Received request to delete advertisement with id: {}", adId);

        userService.deleteAdvertisement(adId);

        log.info("Advertisement deleted successfully with id: {}", adId);

        return ResponseEntity.ok(
                "Advertisement deleted successfully");
    }

    // Search Advertisement
    @GetMapping("/ads/search/{keyword}")
    public ResponseEntity<ApiResponse<List<AdvertisementResponse>>>
    searchAdvertisement(
            @PathVariable String keyword) {

        log.info("Received request to search advertisements with keyword: {}",
                keyword);

        ApiResponse<List<AdvertisementResponse>> responses =
                userService.searchAdvertisement(keyword);

        log.info("Advertisement search completed for keyword: {}", keyword);

        return ResponseEntity.ok(responses);
    }

    // Get Advertisements By User Id
    @GetMapping("/{userId}/ads")
    public ResponseEntity<ApiResponse<List<AdvertisementResponse>>>
    getAdvertisementsByUserId(
            @PathVariable Long userId) {

        log.info("Received request to fetch advertisements for user id: {}",
                userId);

        ApiResponse<List<AdvertisementResponse>> responses =
                userService.getAdvertisementsByUserId(userId);

        log.info("Advertisements fetched successfully for user id: {}", userId);

        return ResponseEntity.ok(responses);
    }

   //message data
    
    @PostMapping("messages/send-to-seller")
    public ResponseEntity<ApiResponse<MessageResponse>>
    sendMessageToSeller(
            @Valid @RequestBody MessageRequest request) {

        log.info("Request received to send message to seller");

        return ResponseEntity.ok(
                userService.sendMessageToSeller(request));
    }

    @PostMapping("messages/send-to-buyer")
    public ResponseEntity<ApiResponse<MessageResponse>>
    sendMessageToBuyer(
            @Valid @RequestBody MessageRequest request) {

        log.info("Request received to send message to buyer");

        return ResponseEntity.ok(
                userService.sendMessageToBuyer(request));
    }

    @GetMapping("messages")
    public ResponseEntity<ApiResponse<List<MessageResponse>>>
    getAllMessages() {

        log.info("Request received to fetch all messages");

        return ResponseEntity.ok(
                userService.getAllMessages());
    }

    @GetMapping("messages/chat/{productId}")
    public ResponseEntity<ApiResponse<List<MessageResponse>>>
    getMessagesByProductId(
            @PathVariable Long productId) {

        log.info(
                "Request received to fetch messages by productId: {}",
                productId);

        return ResponseEntity.ok(
                userService.getMessagesByProductId(productId));
    }

    @GetMapping("messages/buyer/{buyerId}")
    public ResponseEntity<ApiResponse<List<MessageResponse>>>
    getMessagesByBuyer(
            @PathVariable Long buyerId) {

        log.info(
                "Request received to fetch messages by buyerId: {}",
                buyerId);

        return ResponseEntity.ok(
                userService.getMessagesByBuyer(buyerId));
    }

    @GetMapping("messages/seller/{sellerId}")
    public ResponseEntity<ApiResponse<List<MessageResponse>>>
    getMessagesBySeller(
            @PathVariable Long sellerId) {

        log.info(
                "Request received to fetch messages by sellerId: {}",
                sellerId);

        return ResponseEntity.ok(
                userService.getMessagesBySeller(sellerId));
    }

    @PutMapping("messages/{messageId}")
    public ResponseEntity<ApiResponse<MessageResponse>>
    editMessage(
            @PathVariable Long messageId,
            @Valid @RequestBody MessageRequest request) {

        log.info(
                "Request received to edit messageId: {}",
                messageId);

        return ResponseEntity.ok(
                userService.editMessage(
                        messageId,
                        request));
    }

    @DeleteMapping("messages/{messageId}")
    public ResponseEntity<ApiResponse<String>>
    deleteMessage(
            @PathVariable Long messageId) {

        log.info(
                "Request received to delete messageId: {}",
                messageId);

        return ResponseEntity.ok(
                userService.deleteMessage(messageId));
    }

    
}