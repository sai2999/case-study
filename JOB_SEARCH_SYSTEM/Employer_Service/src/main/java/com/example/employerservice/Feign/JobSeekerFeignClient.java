package com.example.employerservice.Feign;



import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.employerservice.dto.JobSeekerDto;

@FeignClient(name = "JobSeeker-SERVICE")
public interface JobSeekerFeignClient {

    // Search Job Seekers By Skill Set
    @GetMapping("/jobseekers/skill/{skillSet}")
    List<JobSeekerDto> findBySkillSet(
            @PathVariable("skillSet") String skillSet);
}
