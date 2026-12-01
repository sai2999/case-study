package com.online_advertisement.Service;

import com.online_advertisement.DTO.MessageRequest;
import com.online_advertisement.DTO.MessageResponse;
import com.online_advertisement.Entity.Message;
import com.online_advertisement.Exception.MessageNotFoundException;
import com.online_advertisement.Repository.MessageRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class MessageService {

    private static final Logger logger =
            LoggerFactory.getLogger(MessageService.class);

    private final MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

   
    public MessageResponse sendMessageToSeller(MessageRequest request) {

        logger.info("Sending message to seller");

        if (request.getChatId() == null) {

            Long generatedChatId =
                    Math.abs(
                            UUID.randomUUID()
                                    .getMostSignificantBits());

            request.setChatId(generatedChatId);

            logger.info("Generated Chat Id: {}", generatedChatId);
        }

        Message message = new Message();

        message.setAdId(request.getAdId());
        message.setAdTitle(request.getAdTitle());
        message.setProductId(request.getProductId());
        message.setProductName(request.getProductName());
        message.setBuyerId(request.getBuyerId());
        message.setSellerId(request.getSellerId());
        message.setMessage(request.getMessage());
        message.setChatId(request.getChatId());

        message.setSentAt(LocalDateTime.now());

        Message saved = messageRepository.save(message);

        logger.info("Message sent successfully");

        return mapToResponse(saved);
    }
    
    public MessageResponse sendMessageToBuyer(MessageRequest request) {

        logger.info("Sending message to buyer");

        Message message = new Message();

        message.setAdId(request.getAdId());
        message.setAdTitle(request.getAdTitle());
        message.setProductId(request.getProductId());
        message.setProductName(request.getProductName());
        message.setBuyerId(request.getBuyerId());
        message.setSellerId(request.getSellerId());
        message.setMessage(request.getMessage());
        message.setChatId(request.getChatId());
        message.setSentAt(LocalDateTime.now());

        Message saved = messageRepository.save(message);

        logger.info("Reply sent successfully");

        return mapToResponse(saved);
    }

    public List<MessageResponse> getAllMessages() {

        logger.info("Fetching all messages");

        return messageRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<MessageResponse> getMessagesByProductId(Long productId) {

        logger.info("Fetching messages by productId {}", productId);

        return messageRepository.findByProductId(productId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<MessageResponse> getMessagesByBuyer(Long buyerId) {

        logger.info("Fetching messages by buyerId {}", buyerId);

        return messageRepository.findByBuyerId(buyerId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<MessageResponse> getMessagesBySeller(Long sellerId) {

        logger.info("Fetching messages by sellerId {}", sellerId);

        return messageRepository.findBySellerId(sellerId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public MessageResponse editMessage(Long messageId,
                                       MessageRequest request) {

        logger.info("Editing message {}", messageId);

        Message existing = messageRepository.findById(messageId)
                .orElseThrow(() -> new MessageNotFoundException(
                        "Message not found with id : " + messageId));

        existing.setMessage(request.getMessage());

        Message updated = messageRepository.save(existing);

        logger.info("Message updated successfully");

        return mapToResponse(updated);
    }

    public String deleteMessage(Long messageId) {

        logger.info("Deleting message {}", messageId);

        Message existing = messageRepository.findById(messageId)
                .orElseThrow(() -> new MessageNotFoundException(
                        "Message not found with id : " + messageId));

        messageRepository.delete(existing);

        logger.info("Message deleted successfully");

        return "Message deleted successfully";
    }

    private MessageResponse mapToResponse(Message message) {

        MessageResponse response = new MessageResponse();

        response.setMessageId(message.getMessageId());
        response.setAdId(message.getAdId());
        response.setAdTitle(message.getAdTitle());
        response.setProductId(message.getProductId());
        response.setProductName(message.getProductName());
        response.setBuyerId(message.getBuyerId());
        response.setSellerId(message.getSellerId());
        response.setMessage(message.getMessage());
        response.setChatId(message.getChatId());
        response.setSentAt(message.getSentAt());

        return response;
    }
}