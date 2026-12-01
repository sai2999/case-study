package com.online_advertisement.Feign;


import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.online_advertisement.DTO.ApiResponse;
import com.online_advertisement.DTO.MessageRequest;
import com.online_advertisement.DTO.MessageResponse;

@FeignClient(name = "MESSAGE-SERVICE",url = "http://localhost:8083")
public interface MessageFeignClient {

    @PostMapping("api/messages/send-to-seller")
    ApiResponse<MessageResponse> sendMessageToSeller(
            @RequestBody MessageRequest request);

    @PostMapping("api/messages/send-to-buyer")
    ApiResponse<MessageResponse> sendMessageToBuyer(
            @RequestBody MessageRequest request);

    @GetMapping("api/messages")
    ApiResponse<List<MessageResponse>> getAllMessages();

    @GetMapping("api/messages/chat/{productId}")
    ApiResponse<List<MessageResponse>> getMessagesByProductId(
            @PathVariable Long chatId);

    @GetMapping("api/messages/buyer/{buyerId}")
    ApiResponse<List<MessageResponse>> getMessagesByBuyer(
            @PathVariable Long buyerId);

    @GetMapping("api/messages/seller/{sellerId}")
    ApiResponse<List<MessageResponse>> getMessagesBySeller(
            @PathVariable Long sellerId);

    @PutMapping("api/messages/{messageId}")
    ApiResponse<MessageResponse> editMessage(
            @PathVariable Long messageId,
            @RequestBody MessageRequest request);

    @DeleteMapping("api/messages/{messageId}")
    ApiResponse<String> deleteMessage(
            @PathVariable Long messageId);
}