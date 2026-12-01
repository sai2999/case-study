package com.online_advertisement.Controller;

import com.online_advertisement.DTO.ApiResponse;
import com.online_advertisement.DTO.MessageRequest;
import com.online_advertisement.DTO.MessageResponse;
import com.online_advertisement.Service.MessageService;

import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/messages")
public class MessageController {

    private static final Logger logger =
            LoggerFactory.getLogger(MessageController.class);

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping("/send-to-seller")
    public ResponseEntity<ApiResponse<MessageResponse>>
    sendMessageToSeller(
            @Valid @RequestBody MessageRequest request) {

        logger.info("Request received to send message to seller");

        MessageResponse response =
                messageService.sendMessageToSeller(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        201,
                        "Message sent to seller successfully",
                        response));
    }

    @PostMapping("/send-to-buyer")
    public ResponseEntity<ApiResponse<MessageResponse>>
    sendMessageToBuyer(
            @Valid @RequestBody MessageRequest request) {

        logger.info("Request received to send message to buyer");

        MessageResponse response =
                messageService.sendMessageToBuyer(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        201,
                        "Message sent to buyer successfully",
                        response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<MessageResponse>>>
    getAllMessages() {

        logger.info("Request received to fetch all messages");

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "Messages fetched successfully",
                        messageService.getAllMessages()));
    }

    @GetMapping("/chat/{productId}")
    public ResponseEntity<ApiResponse<List<MessageResponse>>>
    getMessagesByChatId(
            @PathVariable Long productId) {

        logger.info("Request received to fetch messages by ProductId: {}", productId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "Messages fetched successfully",
                        messageService.getMessagesByProductId(productId)));
    }

    @GetMapping("/buyer/{buyerId}")
    public ResponseEntity<ApiResponse<List<MessageResponse>>>
    getMessagesByBuyer(
            @PathVariable Long buyerId) {

        logger.info("Request received to fetch messages by buyerId: {}", buyerId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "Buyer messages fetched successfully",
                        messageService.getMessagesByBuyer(buyerId)));
    }

    @GetMapping("/seller/{sellerId}")
    public ResponseEntity<ApiResponse<List<MessageResponse>>>
    getMessagesBySeller(
            @PathVariable Long sellerId) {

        logger.info("Request received to fetch messages by sellerId: {}", sellerId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "Seller messages fetched successfully",
                        messageService.getMessagesBySeller(sellerId)));
    }

    @PutMapping("/{messageId}")
    public ResponseEntity<ApiResponse<MessageResponse>>
    editMessage(
            @PathVariable Long messageId,
            @Valid @RequestBody MessageRequest request) {

        logger.info("Request received to edit messageId: {}", messageId);

        MessageResponse response =
                messageService.editMessage(messageId, request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "Message updated successfully",
                        response));
    }

    @DeleteMapping("/{messageId}")
    public ResponseEntity<ApiResponse<String>>
    deleteMessage(
            @PathVariable Long messageId) {

        logger.info("Request received to delete messageId: {}", messageId);

        String response =
                messageService.deleteMessage(messageId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "Message deleted successfully",
                        response));
    }
}