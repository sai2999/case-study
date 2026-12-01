package com.example.Jobseeker.Feign;



import com.example.Jobseeker.dto.FavoriteDTO;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "FAVORITE-SERVICE")
public interface FavoriteFeignClient {

    // Add Favorite
    @PostMapping("/favorites")
    FavoriteDTO addFavorite(@RequestBody FavoriteDTO favorite);

    // View Favorites by JobSeeker
    @GetMapping("/favorites/jobseeker/{jobseekerId}")
    List<FavoriteDTO> getFavoritesByJobSeekerId(
            @PathVariable("jobseekerId") Long jobseekerId);

    // Get Favorite By Id
    @GetMapping("/favorites/{favoriteId}")
    FavoriteDTO getFavoriteById(
            @PathVariable("favoriteId") Long favoriteId);

    // Delete Favorite
    @DeleteMapping("/favorites/{favoriteId}")
    String removeFavorite(
            @PathVariable("favoriteId") Long favoriteId);

    // Apply Job From Basket
    @PostMapping("/favorites/apply/{favoriteId}")
    Object applyFromFavorite(
            @PathVariable("favoriteId") Long favoriteId);
}