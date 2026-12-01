package com.online_advertisement.Feign;

import java.util.List;
import org.springframework.http.MediaType;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.online_advertisement.DTO.AdvertisementRequest;
import com.online_advertisement.DTO.AdvertisementResponse;
import com.online_advertisement.DTO.ApiResponse;

@FeignClient(
        name = "advertisement-service",
        url = "http://localhost:8082"
)
public interface AdvertisementFeignClient {

    
    
    
    @PostMapping(
            value = "/api/advertisements",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    ApiResponse<AdvertisementResponse> postAd(

            @RequestPart("adTitle") String adTitle,

            @RequestPart("userId") Long userId,
            
            @RequestPart("userName") String userName,

 

            @RequestPart("categoryId") Long categoryId,

            @RequestPart("categoryName") String categoryName,

            @RequestPart("productName") String productName,

            @RequestPart("description") String description,

            @RequestPart("price") Double price,

            @RequestPart("image") MultipartFile image
    );


    @GetMapping("/api/advertisements/{adId}")
    ApiResponse<AdvertisementResponse> viewAd(
            @PathVariable("adId") Long adId);

    @GetMapping("/api/advertisements")
    ApiResponse<List<AdvertisementResponse>> viewAllAds();

    @PutMapping("/api/advertisements/{adId}")
    ApiResponse<AdvertisementResponse> updateAd(
            @PathVariable("adId") Long adId,
            @RequestBody AdvertisementRequest request);

    @DeleteMapping("/api/advertisements/{adId}")
    ApiResponse<String> deleteAd(
            @PathVariable("adId") Long adId);

   
    @GetMapping("/api/advertisements/user/{userId}")
    ApiResponse<List<AdvertisementResponse>> getAdvertisementsByUserId(
            @PathVariable("userId") Long userId);

    @GetMapping("/api/advertisements/search")
    ApiResponse<List<AdvertisementResponse>> searchAdvertisement(
            @RequestParam("keyword") String keyword);
    
    
    //For Admin operations
    
    @PutMapping("/api/advertisements/{adId}/approve")
    ApiResponse<AdvertisementResponse> approveAd(
            @PathVariable Long adId);

    @PutMapping("/api/advertisements/{adId}/reject")
    ApiResponse<AdvertisementResponse> rejectAd(
            @PathVariable Long adId);

    
}