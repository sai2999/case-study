package com.example.Favorite.Feign;



import com.example.Favorite.dto.ApplyJobRequestDTO;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "JobApplication-SERVICE")
public interface JobApplicationFeignClient {

	@PostMapping("/applications/apply")
    Object applyJob(
            @RequestBody ApplyJobRequestDTO request);
}