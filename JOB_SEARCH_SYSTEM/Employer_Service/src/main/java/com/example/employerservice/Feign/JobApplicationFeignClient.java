package com.example.employerservice.Feign;



import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.employerservice.dto.JobApplicationDto;

@FeignClient(name = "JobApplication-SERVICE")
public interface JobApplicationFeignClient {

    // View All Applications
    @GetMapping("/applications")
    List<JobApplicationDto> viewApplications();

    // View Applications By Job Id
    @GetMapping("/applications/job/{jobId}")
    List<JobApplicationDto> getApplicationsByJobId(
            @PathVariable("jobId") Long jobId);
    
    
    @GetMapping("/applications/employer/{employerId}")
    List<JobApplicationDto> getApplicationsByEmployerId(
    @PathVariable Long employerId);
    
    
}