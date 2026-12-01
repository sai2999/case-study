package com.example.Jobseeker.Feign;



import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.Jobseeker.dto.ApplyJobRequest;

@FeignClient(name = "JobApplication-SERVICE")
public interface JobApplicationFeignClient {

    @PostMapping("/applications/apply")
    String applyJob(@RequestBody ApplyJobRequest request);

}