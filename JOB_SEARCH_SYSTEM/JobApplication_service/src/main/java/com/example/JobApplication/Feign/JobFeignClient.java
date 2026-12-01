package com.example.JobApplication.Feign;



import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.JobApplication.dto.JobDto;

@FeignClient(name = "JOB-SERVICE")
public interface JobFeignClient {

    @GetMapping("/jobs/{jobId}")
    JobDto getJobById(@PathVariable("jobId") Long jobId);
}