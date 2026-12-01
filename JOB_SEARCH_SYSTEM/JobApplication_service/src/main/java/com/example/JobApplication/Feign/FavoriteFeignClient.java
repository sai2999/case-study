package com.example.JobApplication.Feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "FAVORITE-SERVICE")
public interface FavoriteFeignClient {

    @DeleteMapping(
            "/favorites/job/{jobId}/jobseeker/{jobSeekerId}"
    )
    String deleteFavoriteByJobAndJobSeeker(
            @PathVariable("jobId") Long jobId,
            @PathVariable("jobSeekerId") Long jobSeekerId
    );
}