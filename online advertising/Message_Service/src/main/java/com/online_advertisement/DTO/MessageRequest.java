package com.online_advertisement.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class MessageRequest {

    
    private String adTitle;
    private Long productId;
    private String productName;

 

    
    @NotNull(message = "Advertisement Id is required")
    private Long adId;

    @NotNull(message = "Buyer Id is required")
    private Long buyerId;

    @NotNull(message = "Seller Id is required")
    private Long sellerId;

    @NotBlank(message = "Message cannot be empty")
    private String message;

    
    private Long chatId;

    public MessageRequest() {
    }

    public MessageRequest(Long adId, String adTitle,
                          Long productId, String productName,
                          Long buyerId, Long sellerId,
                          String message, Long chatId) {
        this.adId = adId;
        this.adTitle = adTitle;
        this.productId = productId;
        this.productName = productName;
        this.buyerId = buyerId;
        this.sellerId = sellerId;
        this.message = message;
        this.chatId = chatId;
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
}