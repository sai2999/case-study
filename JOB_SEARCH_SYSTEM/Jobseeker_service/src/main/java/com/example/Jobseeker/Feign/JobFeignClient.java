package com.example.Jobseeker.Feign;

import com.example.Jobseeker.dto.Jobdto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "JOB-SERVICE")
public interface JobFeignClient {

    @GetMapping("/jobs/search")
    List<Jobdto> searchJob(@RequestParam("title") String title);

    @GetMapping("/jobs/skills")
    List<Jobdto> searchBySkills(@RequestParam("skills") String skills);

    @GetMapping("/jobs/company")
    List<Jobdto> searchByCompany(@RequestParam("company") String company);

    @GetMapping("/jobs/location")
    List<Jobdto> searchByLocation(@RequestParam("location") String location);

    @GetMapping("/jobs/{id}")
    Jobdto getJobById(@PathVariable("id") Long id);
}