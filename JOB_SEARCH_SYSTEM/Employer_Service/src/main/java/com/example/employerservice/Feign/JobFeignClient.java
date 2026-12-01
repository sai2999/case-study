package com.example.employerservice.Feign;



import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;


import com.example.employerservice.dto.JobDto;

@FeignClient(name = "JOB-SERVICE")
public interface JobFeignClient {

    @PostMapping("/jobs")
    JobDto createJob(@RequestBody JobDto jobDto);
    
    @PutMapping("/jobs/{id}")
    JobDto updateJob(
            @PathVariable("id") Long id,
            @RequestBody JobDto job);

    @GetMapping("/jobs/employer/{employerId}")
    List<JobDto> getJobsByEmployerId(
            @PathVariable("employerId") Long employerId);

    @DeleteMapping("/jobs/{id}")
    void deleteJob(
            @PathVariable("id") Long id);
    

     @GetMapping("/jobs/{id}")
      JobDto getJobById(@PathVariable("id") Long id);

    

}