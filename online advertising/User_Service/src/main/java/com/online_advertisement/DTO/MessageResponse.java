package com.online_advertisement.DTO;


import java.time.LocalDateTime;

public class MessageResponse {

    private Long messageId;

    private Long adId;
    private String adTitle;

    private Long productId;
    private String productName;

    private Long buyerId;
    private Long sellerId;

    private String message;

    private Long chatId;

    private LocalDateTime sentAt;

    public MessageResponse() {
    }

    public MessageResponse(Long messageId,
                           Long adId,
                           String adTitle,
                           Long productId,
                           String productName,
                           Long buyerId,
                           Long sellerId,
                           String message,
                           Long chatId,
                           LocalDateTime sentAt) {
        this.messageId = messageId;
        this.adId = adId;
        this.adTitle = adTitle;
        this.productId = productId;
        this.productName = productName;
        this.buyerId = buyerId;
        this.sellerId = sellerId;
        this.message = message;
        this.chatId = chatId;
        this.sentAt = sentAt;
    }

    public Long getMessageId() {
        return messageId;
    }

    public void setMessageId(Long messageId) {
        this.messageId = messageId;
    }

    public Long getAdId() {
        return adId;
    }

    public void setAdId(Long adId) {
        this.adId = adId;
    }

    public String getAdTitle() {
        return adTitle;
    }

    public void setAdTitle(String adTitle) {
        this.adTitle = adTitle;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Long getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(Long buyerId) {
        this.buyerId = buyerId;
    }

    public Long getSellerId() {
        return sellerId;
    }

    public void setSellerId(Long sellerId) {
        this.sellerId = sellerId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getChatId() {
        return chatId;
    }

    public void setChatId(Long chatId) {
        this.chatId = chatId;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }
}