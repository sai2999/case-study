package com.online_advertisement.Service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.online_advertisement.DTO.AdvertisementRequest;
import com.online_advertisement.DTO.AdvertisementResponse;
import com.online_advertisement.DTO.ApiResponse;
import com.online_advertisement.DTO.MessageRequest;
import com.online_advertisement.DTO.MessageResponse;
import com.online_advertisement.DTO.RegisterRequest;
import com.online_advertisement.DTO.UserResponse;
import com.online_advertisement.Entity.user;
import com.online_advertisement.Exception.MessageNotFoundException;
import com.online_advertisement.Exception.ResourceNotFoundException;
import com.online_advertisement.Feign.AdvertisementFeignClient;
import com.online_advertisement.Feign.MessageFeignClient;
import com.online_advertisement.Repository.UserRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;




@Service
public class UserService {

    private final UserRepository userRepository;
    private final AdvertisementFeignClient advertisementFeignClient;
    
    private final MessageFeignClient messageFeignClient;


    private static final Logger log =
            LoggerFactory.getLogger(UserService.class);

    public UserService(
            UserRepository userRepository,
            AdvertisementFeignClient advertisementFeignClient,MessageFeignClient messageFeignClient) {

        this.userRepository = userRepository;
        this.advertisementFeignClient = advertisementFeignClient;
            this.messageFeignClient = messageFeignClient;
        
    }

    // Get User By Id
    public UserResponse getUserById(Long id) {

        log.info("Fetching user with id : {}", id);

        user user = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("User not found with id : {}", id);
                    return new ResourceNotFoundException(
                            "User Not Found");
                });

        log.info("User fetched successfully");

        return mapToResponse(user);
    }

    // Get All Users
    public List<UserResponse> getAllUsers() {

        log.info("Fetching all users");

        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Update User
    public UserResponse updateUser(
            Long id,
            RegisterRequest request) {

        log.info("Updating user with id : {}", id);

        user user = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("User not found with id : {}", id);
                    return new ResourceNotFoundException(
                            "User Not Found");
                });

        user.setUserName(request.getUserName());
        user.setContactNo(request.getContactNo());
        user.setAddress(request.getAddress());

        user updatedUser = userRepository.save(user);

        log.info("User updated successfully. User Id : {}", id);

        return mapToResponse(updatedUser);
    }

    private UserResponse mapToResponse(user user) {

        UserResponse response = new UserResponse();

        response.setUserId(user.getUserId());
        response.setUserName(user.getUserName());
        response.setEmail(user.getEmail());
        response.setContactNo(user.getContactNo());
        response.setAddress(user.getAddress());
        response.setRole(
                user.getRole() != null
                        ? user.getRole().name()
                        : null);

        return response;
    }

    // Post Advertisement
   
    public ApiResponse<AdvertisementResponse> postAd(
            AdvertisementRequest request,
            MultipartFile image) {

        log.info("Posting advertisement");

        return advertisementFeignClient.postAd(
                request.getAdTitle(),
                request.getUserId(),
                request.getUserName(),

                request.getCategoryId(),
                request.getCategoryName(),
                request.getProductName(),
                request.getDescription(),
                request.getPrice(),
                image
        );
    }
    
    // Update Advertisement
    public ApiResponse<AdvertisementResponse> updateAdvertisement(
            Long adId,
            AdvertisementRequest request) {

        log.info("Updating advertisement with id : {}", adId);

        return advertisementFeignClient.updateAd(
                adId,
                request);
    }

    // Get All Advertisements
    public ApiResponse<List<AdvertisementResponse>> getAllAdvertisements() {

        log.info("Fetching all advertisements");

        return advertisementFeignClient.viewAllAds();
    }

    // Get Advertisement By Id
    public ApiResponse<AdvertisementResponse> getAdvertisementById(
            Long adId) {

        log.info("Fetching advertisement with id : {}", adId);

        return advertisementFeignClient.viewAd(adId);
    }

    // Delete Advertisement
    public void deleteAdvertisement(
            Long adId) {

        log.info("Deleting advertisement with id : {}", adId);

        advertisementFeignClient.deleteAd(adId);

        log.info("Advertisement deleted successfully");
    }

    // Search Advertisement
    public ApiResponse<List<AdvertisementResponse>> searchAdvertisement(
            String keyword) {

        log.info("Searching advertisements with keyword : {}",
                keyword);

        return advertisementFeignClient.searchAdvertisement(keyword);
    }

   
    // Get Advertisements By User Id
    public ApiResponse<List<AdvertisementResponse>> getAdvertisementsByUserId(
            Long userId) {

        log.info(
                "Fetching advertisements posted by user id : {}",
                userId);

        return advertisementFeignClient
                .getAdvertisementsByUserId(userId);
    }
    
    
    
    //Message data
    
    
    
    public ApiResponse<MessageResponse> sendMessageToSeller(
            MessageRequest request) {

        log.info("Sending message to seller");

        validateMessageRequest(request);

        ApiResponse<MessageResponse> response =
                messageFeignClient.sendMessageToSeller(request);

        log.info("Message sent to seller successfully");

        return response;
    }

    public ApiResponse<MessageResponse> sendMessageToBuyer(
            MessageRequest request) {

        log.info("Sending message to buyer");

        validateMessageRequest(request);

        ApiResponse<MessageResponse> response =
                messageFeignClient.sendMessageToBuyer(request);

        log.info("Message sent to buyer successfully");

        return response;
    }

    public ApiResponse<List<MessageResponse>> getAllMessages() {

        log.info("Fetching all messages");

        return messageFeignClient.getAllMessages();
    }

    public ApiResponse<List<MessageResponse>> getMessagesByProductId(
            Long productId) {

        log.info("Fetching messages for productId : {}", productId);

        if (productId == null || productId <= 0) {
            throw new IllegalArgumentException(
                    "ProductID must be greater than zero");
        }

        return messageFeignClient.getMessagesByProductId(productId);
    }

    public ApiResponse<List<MessageResponse>> getMessagesByBuyer(
            Long buyerId) {

        log.info("Fetching messages for buyerId : {}", buyerId);

        if (buyerId == null || buyerId <= 0) {
            throw new IllegalArgumentException(
                    "Buyer Id must be greater than zero");
        }

        return messageFeignClient.getMessagesByBuyer(buyerId);
    }

    public ApiResponse<List<MessageResponse>> getMessagesBySeller(
            Long sellerId) {

        log.info("Fetching messages for sellerId : {}", sellerId);

        if (sellerId == null || sellerId <= 0) {
            throw new IllegalArgumentException(
                    "Seller Id must be greater than zero");
        }

        return messageFeignClient.getMessagesBySeller(sellerId);
    }

    public ApiResponse<MessageResponse> editMessage(
            Long messageId,
            MessageRequest request) {

        log.info("Editing message : {}", messageId);

        if (messageId == null || messageId <= 0) {
            throw new MessageNotFoundException(
                    "Invalid Message Id");
        }

        if (request == null ||
                request.getMessage() == null ||
                request.getMessage().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Message cannot be empty");
        }

        ApiResponse<MessageResponse> response =
                messageFeignClient.editMessage(
                        messageId,
                        request);

        log.info("Message updated successfully");

        return response;
    }

    public ApiResponse<String> deleteMessage(
            Long messageId) {

        log.info("Deleting message : {}", messageId);

        if (messageId == null || messageId <= 0) {
            throw new MessageNotFoundException(
                    "Invalid Message Id");
        }

        ApiResponse<String> response =
                messageFeignClient.deleteMessage(messageId);

        log.info("Message deleted successfully");

        return response;
    }

    private void validateMessageRequest(
            MessageRequest request) {

        if (request == null) {
            throw new IllegalArgumentException(
                    "Request cannot be null");
        }

        if (request.getBuyerId() == null) {
            throw new IllegalArgumentException(
                    "Buyer Id is required");
        }

        if (request.getSellerId() == null) {
            throw new IllegalArgumentException(
                    "Seller Id is required");
        }

        if (request.getChatId() == null) {
        	 Long generatedChatId =
        	            Math.abs(
        	                    UUID.randomUUID()
        	                            .getMostSignificantBits());

        	    request.setChatId(generatedChatId);
        }

        if (request.getMessage() == null
                || request.getMessage().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Message cannot be empty");
        }
    }
}