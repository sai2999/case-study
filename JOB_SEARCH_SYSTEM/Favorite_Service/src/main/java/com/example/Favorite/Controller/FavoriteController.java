package com.example.Favorite.Controller;

import com.example.Favorite.Entity.Favorite;
import com.example.Favorite.Service.FavoriteService;
import com.example.Favorite.dto.BasketItemDto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/favorites")
public class FavoriteController {

    private static final Logger logger =
            LoggerFactory.getLogger(FavoriteController.class);

    @Autowired
    private FavoriteService service;

    // Add Favorite
    @PostMapping
    public Favorite addFavorite(@RequestBody Favorite favorite) {

        logger.info(
                "Received request to add favorite for JobSeekerId={} and JobId={}",
                favorite.getJobseekerId(),
                favorite.getJobId());

        Favorite savedFavorite = service.addFavorite(favorite);

        logger.info(
                "Favorite created successfully with FavoriteId={}",
                savedFavorite.getFavoriteId());

        return savedFavorite;
    }

    // Get All Favorites
    @GetMapping
    public List<Favorite> getAllFavorites() {

        logger.info("Received request to fetch all favorites");

        List<Favorite> favorites = service.getAllFavorites();

        logger.info("Returning {} favorites", favorites.size());

        return favorites;
    }

    // Get Favorite By Id
    @GetMapping("/{favoriteId}")
    public Favorite getFavoriteById(@PathVariable Long favoriteId) {

        logger.info(
                "Received request to fetch favorite with FavoriteId={}",
                favoriteId);

        Favorite favorite = service.getFavoriteById(favoriteId);

        logger.info(
                "Favorite retrieved successfully with FavoriteId={}",
                favoriteId);

        return favorite;
    }

    // Get Favorites By JobSeeker Id
    @GetMapping("/jobseeker/{jobseekerId}")
    public List<BasketItemDto> getFavoritesByJobSeekerId(
            @PathVariable Long jobseekerId) {

        logger.info(
                "Received request to fetch favorites for JobSeekerId={}",
                jobseekerId);

        List<BasketItemDto> favorites =
                service.getFavoritesByJobSeekerId(jobseekerId);

        logger.info(
                "Returning {} favorites for JobSeekerId={}",
                favorites.size(),
                jobseekerId);

        return favorites;
    }

    // Remove Favorite
    @DeleteMapping("/{favoriteId}")
    public String removeFavorite(@PathVariable Long favoriteId) {

        logger.info(
                "Received request to remove FavoriteId={}",
                favoriteId);

        service.removeFavorite(favoriteId);

        logger.info(
                "Favorite removed successfully with FavoriteId={}",
                favoriteId);

        return "Favorite removed successfully";
    }

    // Apply Job From Favorite
    @PostMapping("/apply/{favoriteId}")
    public ResponseEntity<Object> applyFromFavorite(
            @PathVariable Long favoriteId) {

        logger.info(
                "Received request to apply job from FavoriteId={}",
                favoriteId);

        Object response =
                service.applyFromFavorite(favoriteId);

        logger.info(
                "Job application completed successfully for FavoriteId={}",
                favoriteId);

        return ResponseEntity.ok(response);
    }

    // Get Favorite Job Details By Job Id
    @GetMapping("/jobs/{jobId}")
    public BasketItemDto getFavoriteJobDetails(
            @PathVariable Long jobId) {

        logger.info(
                "Received request to fetch job details for JobId={}",
                jobId);

        BasketItemDto basketItem =
                service.getBasketItem(jobId);

        logger.info(
                "Job details returned successfully for JobId={}",
                jobId);

        return basketItem;
    }
    
    //delete favorite by jobid and jobseeker id
    @DeleteMapping("/job/{jobId}/jobseeker/{jobSeekerId}")
    public String deleteFavoriteByJobAndJobSeeker(
            @PathVariable Long jobId,
            @PathVariable Long jobSeekerId) {

        service.deleteFavoriteByJobAndJobSeeker(
                jobId,
                jobSeekerId);

        return "Favorite removed successfully";
    }
}