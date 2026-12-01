package com.example.Favorite.Service;

import com.example.Favorite.Entity.Favorite;
import com.example.Favorite.Exception.ResourceNotFoundException;
import com.example.Favorite.Feign.JobApplicationFeignClient;
import com.example.Favorite.Feign.JobFeignClient;
import com.example.Favorite.Repository.FavoriteRepository;
import com.example.Favorite.dto.ApplyJobRequestDTO;
import com.example.Favorite.dto.BasketItemDto;
import com.example.Favorite.dto.JobDto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoriteService {

    private static final Logger logger =
            LoggerFactory.getLogger(FavoriteService.class);

    @Autowired
    private FavoriteRepository repository;

    @Autowired
    private JobApplicationFeignClient jobApplicationFeignClient;

    @Autowired
    private JobFeignClient jobFeignClient;

    // Add favorite
    public Favorite addFavorite(Favorite favorite) {

        logger.info("Adding favorite for JobSeekerId={} and JobId={}",
                favorite.getJobseekerId(),
                favorite.getJobId());

        Favorite savedFavorite = repository.save(favorite);

        logger.info("Favorite added successfully with FavoriteId={}",
                savedFavorite.getFavoriteId());

        return savedFavorite;
    }

    // Get all favorites
    public List<Favorite> getAllFavorites() {

        logger.info("Fetching all favorites");

        List<Favorite> favorites = repository.findAll();

        logger.info("Total favorites found: {}", favorites.size());

        return favorites;
    }

    // Get favorite by id
    public Favorite getFavoriteById(Long favoriteId) {

        logger.info("Fetching favorite with FavoriteId={}", favoriteId);

        return repository.findById(favoriteId)
                .orElseThrow(() -> {
                    logger.error("Favorite not found with FavoriteId={}", favoriteId);
                    return new ResourceNotFoundException(
                            "Favorite not found with id: " + favoriteId);
                });
    }

    // Get favorites by job seeker id
    public List<BasketItemDto> getFavoritesByJobSeekerId(Long jobseekerId) {

        logger.info("Fetching favorites for JobSeekerId={}", jobseekerId);

        List<Favorite> favorites =
                repository.findByJobseekerId(jobseekerId);

        logger.info("Found {} favorites for JobSeekerId={}",
                favorites.size(),
                jobseekerId);

        return favorites.stream()
                .map(favorite -> {

                    logger.debug("Fetching Job details for JobId={}",
                            favorite.getJobId());

                    JobDto job =
                            jobFeignClient.getJobById(
                                    favorite.getJobId());

                    BasketItemDto basket =
                            new BasketItemDto();

                    basket.setFavoriteId(
                            favorite.getFavoriteId());

                    basket.setJobId(job.getJobId());
                    basket.setSalary(job.getSalary());
                    basket.setJobTitle(job.getJobTitle());
                    basket.setLocation(job.getLocation());
                    basket.setCompany(job.getCompany());
                    basket.setSkills(job.getSkills());

                    logger.debug(
                            "Basket item prepared for FavoriteId={} JobId={}",
                            favorite.getFavoriteId(),
                            job.getJobId());

                    return basket;
                })
                .toList();
    }

    // Remove favorite
    public void removeFavorite(Long favoriteId) {

        logger.info("Removing favorite with FavoriteId={}", favoriteId);

        Favorite favorite = repository.findById(favoriteId)
                .orElseThrow(() -> {
                    logger.error("Favorite not found with FavoriteId={}", favoriteId);
                    return new ResourceNotFoundException(
                            "Favorite not found with id: " + favoriteId);
                });

        repository.delete(favorite);

        logger.info("Favorite deleted successfully with FavoriteId={}",
                favoriteId);
    }

    // Apply Job from Favorite
    public Object applyFromFavorite(Long favoriteId) {

        logger.info("Applying job from favorite with FavoriteId={}",
                favoriteId);

        Favorite favorite = repository.findById(favoriteId)
                .orElseThrow(() -> {
                    logger.error("Favorite not found with FavoriteId={}",
                            favoriteId);
                    return new RuntimeException("Favorite not found");
                });

        ApplyJobRequestDTO request = new ApplyJobRequestDTO();
        request.setJobId(favorite.getJobId());
        request.setJobSeekerId(favorite.getJobseekerId());

        logger.info(
                "Submitting application for JobId={} and JobSeekerId={}",
                favorite.getJobId(),
                favorite.getJobseekerId());

        Object response = jobApplicationFeignClient.applyJob(request);

        if (response != null) {

            logger.info(
                    "Application successful. Removing favorite with FavoriteId={}",
                    favoriteId);

            repository.deleteById(favoriteId);
        } else {

            logger.warn(
                    "Application failed or returned null for FavoriteId={}",
                    favoriteId);
        }

        return response;
    }

    // Get favorite by JobId
    public BasketItemDto getBasketItem(Long jobId) {

        logger.info("Fetching basket item for JobId={}", jobId);

        JobDto job = jobFeignClient.getJobById(jobId);

        BasketItemDto basket = new BasketItemDto();

        basket.setJobId(job.getJobId());
        basket.setSalary(job.getSalary());
        basket.setJobTitle(job.getJobTitle());
        basket.setLocation(job.getLocation());
        basket.setCompany(job.getCompany());
        basket.setSkills(job.getSkills());

        logger.info("Basket item prepared successfully for JobId={}",
                jobId);

        return basket;
    }
    
    //Delete favorite by jobid and jobseekeer id
    public void deleteFavoriteByJobAndJobSeeker(
            Long jobId,
            Long jobSeekerId) {

        Favorite favorite =
                repository
                        .findByJobIdAndJobseekerId(
                                jobId,
                                jobSeekerId)
                        .orElse(null);

        if (favorite != null) {

            logger.info(
                    "Deleting favorite for JobId={} JobSeekerId={}",
                    jobId,
                    jobSeekerId);

            repository.delete(favorite);
        }
    }
}