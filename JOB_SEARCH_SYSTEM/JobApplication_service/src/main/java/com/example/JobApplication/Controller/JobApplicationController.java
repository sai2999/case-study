package com.example.JobApplication.Controller;

import com.example.JobApplication.Entity.JobApplication;
import com.example.JobApplication.Service.JobApplicationService;
import com.example.JobApplication.dto.ApplyJobRequestDTO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
public class JobApplicationController {

    private static final Logger log =
            LoggerFactory.getLogger(JobApplicationController.class);

    @Autowired
    private JobApplicationService service;

    // Apply Job
    @PostMapping("/apply")
    public JobApplication applyJob(
            @RequestBody ApplyJobRequestDTO request) {

        log.info(
                "Received job application request. Job ID: {}, JobSeeker ID: {}",
                request.getJobId(),
                request.getJobSeekerId());

        return service.applyJob(
                request.getJobId(),
                request.getJobSeekerId());
    }

    // View All Applications
    @GetMapping
    public List<JobApplication> getAllApplications() {

        log.info("Received request to fetch all job applications");

        return service.viewApplications();
    }

    // Get Application By Id
    @GetMapping("/{applicationId}")
    public JobApplication getApplicationById(
            @PathVariable Long applicationId) {

        log.info("Received request to fetch application with ID: {}",
                applicationId);

        return service.getApplicationById(applicationId);
    }

    // Get Applications By Job Id
    @GetMapping("/job/{jobId}")
    public List<JobApplication> getApplicationsByJobId(
            @PathVariable Long jobId) {

        log.info("Received request to fetch applications for Job ID: {}",
                jobId);

        return service.getApplicationsByJobId(jobId);
    }

    // Get Applications By JobSeeker Id
    @GetMapping("/jobseeker/{jobSeekerId}")
    public List<JobApplication> getApplicationsByJobSeekerId(
            @PathVariable Long jobSeekerId) {

        log.info(
                "Received request to fetch applications for JobSeeker ID: {}",
                jobSeekerId);

        return service.getApplicationsByJobSeekerId(jobSeekerId);
    }

    // Update Application Status
    @PutMapping("/{applicationId}")
    public JobApplication updateApplicationStatus(
            @PathVariable Long applicationId,
            @RequestParam String status) {

        log.info(
                "Received request to update application status. Application ID: {}, Status: {}",
                applicationId,
                status);

        return service.updateApplicationStatus(
                applicationId,
                status);
    }

    // Delete Application
    @DeleteMapping("/{applicationId}")
    public String deleteApplication(
            @PathVariable Long applicationId) {

        log.info("Received request to delete application with ID: {}",
                applicationId);

        service.deleteApplication(applicationId);

        return "Application deleted successfully";
    }

    // Get Applications By Employer Id
    @GetMapping("/employer/{employerId}")
    public ResponseEntity<List<JobApplication>>
    getApplicationsByEmployerId(
            @PathVariable Long employerId) {

        log.info(
                "Received request to fetch applications for Employer ID: {}",
                employerId);

        List<JobApplication> applications =
                service.getApplicationsByEmployerId(employerId);

        return ResponseEntity.ok(applications);
    }
}