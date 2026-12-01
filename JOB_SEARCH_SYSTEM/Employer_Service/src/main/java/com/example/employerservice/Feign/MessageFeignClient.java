package com.example.employerservice.Feign;

import com.example.employerservice.dto.MessageDto;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name ="MESSAGE-SERVICE")
public interface MessageFeignClient {

    @PostMapping("/messages/jobseeker")
    MessageDto sendMessageToJobSeeker(
            @RequestBody MessageDto message);

    @GetMapping("/messages/jobseeker/{jobSeekerId}")
    List<MessageDto> viewMessagesSentByJobSeeker(
            @PathVariable("jobSeekerId") Long jobSeekerId);

    @GetMapping("/messages/job/{jobId}")
    List<MessageDto> viewMessagesReceivedByJobId(
            @PathVariable("jobId") Long jobId);
}