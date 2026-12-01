package com.example.AuthService.Feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.AuthService.Dto.JobSeekerDto;

@FeignClient(name = "JOBSEEKER-SERVICE")
public interface JobSeekerServiceClient {

    @GetMapping("/jobseekers/{id}")
    JobSeekerDto getJobSeekerById(@PathVariable("id") Long id);
    

    @GetMapping("/jobseekers/email/{email}")
    JobSeekerDto getJobSeekerByEmail(
            @PathVariable("email") String email);
    
    
    @PostMapping("/jobseekers")
    JobSeekerDto createJobSeeker(@RequestBody JobSeekerDto jobSeekerDto);

}