package com.example.Favorite.Feign;



import com.example.Favorite.dto.JobDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "JOB-SERVICE"
)
public interface JobFeignClient {

    @GetMapping("/jobs/{Id}")
    JobDto getJobById(@PathVariable("Id") Long jobId);
}