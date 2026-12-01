package com.example.Message.Controller;

import com.example.Message.Entity.Message;
import com.example.Message.Service.MessageService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private static final Logger log =
            LoggerFactory.getLogger(MessageController.class);

    private final MessageService service;

    public MessageController(MessageService service) {
        this.service = service;
    }

    // Send Message to Shortlisted JobSeeker
    @PostMapping("/jobseeker")
    public Message sendMessageToJobSeeker(
            @RequestBody Message message) {

        log.info("Received request to send message to JobSeeker ID: {}",
                message.getJobseekerId());

        return service.sendMessageToJobSeeker(message);
    }

    // View All Messages
    @GetMapping
    public ResponseEntity<List<Message>> getAllMessages() {

        log.info("Received request to fetch all messages");

        List<Message> messages = service.getAllMessages();

        return new ResponseEntity<>(
                messages,
                HttpStatus.OK);
    }

    // View Messages Sent By JobSeeker
    @GetMapping("/jobseeker/{jobSeekerId}")
    public List<Message> viewMessagesSentByJobSeeker(
            @PathVariable Long jobSeekerId) {

        log.info(
                "Received request to fetch messages for JobSeeker ID: {}",
                jobSeekerId);

        return service.viewMessagesSentByJobSeeker(jobSeekerId);
    }

    // View Messages Received By Job Id
    @GetMapping("/job/{jobId}")
    public List<Message> viewMessagesReceivedByJobId(
            @PathVariable Long jobId) {

        log.info(
                "Received request to fetch messages for Job ID: {}",
                jobId);

        return service.viewMessagesReceivedByJobId(jobId);
    }

    // Send Message To Employer
    @PostMapping("/employer")
    public Message sendMessageToEmployer(
            @RequestBody Message message) {

        log.info(
                "Received request to send message to Employer ID: {}",
                message.getEmployerId());

        return service.sendMessageToEmployer(message);
    }

    // View Messages Received By Employer
    @GetMapping("/employer/{employerId}")
    public List<Message> viewMessagesReceivedByEmployer(
            @PathVariable Long employerId) {

        log.info(
                "Received request to fetch messages for Employer ID: {}",
                employerId);

        return service.viewMessagesReceivedByEmployer(employerId);
    }
}