package com.example.employerservice.Controller;

import com.example.employerservice.Entity.Employer;
import com.example.employerservice.Service.EmployerService;
import com.example.employerservice.dto.JobApplicationDto;
import com.example.employerservice.dto.JobDto;
import com.example.employerservice.dto.JobSeekerDto;
import com.example.employerservice.dto.MessageDto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/employers")
public class EmployerController {

    private static final Logger log =
            LoggerFactory.getLogger(EmployerController.class);

    @Autowired
    private EmployerService employerService;

    // Create Employer
    @PostMapping
    public Employer createEmployer(
            @Valid @RequestBody Employer employer) {

        log.info("Received request to create employer");

        return employerService.saveEmployer(employer);
    }

    // Get Employer By Id
    @GetMapping("id/{id}")
    public Employer getEmployerById(@PathVariable Long id) {

        log.info("Received request to fetch employer with ID: {}", id);

        return employerService.getEmployerById(id);
    }

    // Get All Employers
    @GetMapping
    public List<Employer> getAllEmployers() {

        log.info("Received request to fetch all employers");

        return employerService.getAllEmployers();
    }

    // Update Employer
    @PutMapping("id/{id}")
    public Employer updateEmployer(
            @PathVariable Long id,
            @Valid @RequestBody Employer employer) {

        log.info("Received request to update employer with ID: {}", id);

        return employerService.updateEmployer(id, employer);
    }

    // Delete Employer
    @DeleteMapping("id/{id}")
    public String deleteEmployer(@PathVariable Long id) {

        log.info("Received request to delete employer with ID: {}", id);

        employerService.deleteEmployer(id);

        return "Employer deleted successfully";
    }

    // Post Job
    @PostMapping("/{employerId}/jobs")
    public ResponseEntity<JobDto> postJob(
            @PathVariable Long employerId,
            @Valid @RequestBody JobDto jobDto) {

        log.info("Received request to post job for Employer ID: {}", employerId);

        JobDto response = employerService.postJob(employerId, jobDto);

        return ResponseEntity.ok(response);
    }

    // Update Job
    @PutMapping("/jobs/{id}")
    public JobDto updateJob(
            @PathVariable Long id,
            @Valid @RequestBody JobDto jobDto) {

        log.info("Received request to update Job ID: {}", id);

        return employerService.updateJob(id, jobDto);
    }

    // Get Job By Id
    @GetMapping("/jobs/{id}")
    public JobDto getJobById(@PathVariable Long id) {

        log.info("Received request to fetch Job ID: {}", id);

        return employerService.getJobById(id);
    }

    // Get Jobs By Employer Id
    @GetMapping("/{employerId}/jobs")
    public List<JobDto> getJobsByEmployerId(
            @PathVariable Long employerId) {

        log.info("Received request to fetch jobs for Employer ID: {}", employerId);

        return employerService.getJobsByEmployerId(employerId);
    }

    // Delete Job
    @DeleteMapping("/jobs/{id}")
    public String deleteJob(@PathVariable Long id) {

        log.info("Received request to delete Job ID: {}", id);

        return employerService.deleteJob(id);
    }

    // View All Applications
    @GetMapping("/applications")
    public List<JobApplicationDto> viewApplications() {

        log.info("Received request to fetch all job applications");

        return employerService.viewApplications();
    }

    // View Applications By Job Id
    @GetMapping("/jobs/{jobId}/applications")
    public List<JobApplicationDto> getApplicationsByJobId(
            @PathVariable Long jobId) {

        log.info("Received request to fetch applications for Job ID: {}", jobId);

        return employerService.getApplicationsByJobId(jobId);
    }

    // Search Job Seekers By Skill
    @GetMapping("/jobseekers/skill/{skillSet}")
    public List<JobSeekerDto> findBySkillSet(
            @PathVariable String skillSet) {

        log.info("Received request to search job seekers with skill: {}", skillSet);

        return employerService.findBySkillSet(skillSet);
    }

    // Send Message To Job Seeker
    @PostMapping("/send")
    public MessageDto sendMessageToJobSeeker(
            @Valid @RequestBody MessageDto messageDto) {

        log.info("Received request to send message to job seeker");

        return employerService.sendMessageToJobSeeker(messageDto);
    }

    // View Messages Sent By Job Seeker
    @GetMapping("/jobseeker/{jobSeekerId}")
    public List<MessageDto> viewMessagesSentByJobSeeker(
            @PathVariable Long jobSeekerId) {

        log.info("Received request to fetch messages sent by Job Seeker ID: {}",
                jobSeekerId);

        return employerService.viewMessagesSentByJobSeeker(jobSeekerId);
    }

    // View Messages Received By Job Id
    @GetMapping("/job/{jobId}")
    public List<MessageDto> viewMessagesReceivedByJobId(
            @PathVariable Long jobId) {

        log.info("Received request to fetch messages received for Job ID: {}",
                jobId);

        return employerService.viewMessagesReceivedByJobId(jobId);
    }

    // Get Employer By Email
    @GetMapping("/email/{email}")
    public Employer getEmployerByEmail(
            @PathVariable String email) {

        log.info("Received request to fetch employer by email: {}", email);

        return employerService.getEmployerByEmail(email);
    }

    // Get Applications By Employer Id
    @GetMapping("/{employerId}/applications")
    public ResponseEntity<List<JobApplicationDto>> getApplicationsByEmployerId(
            @PathVariable Long employerId) {

        log.info("Received request to fetch applications for Employer ID: {}",
                employerId);

        List<JobApplicationDto> applications =
                employerService.getApplicationsByEmployerId(employerId);

        return ResponseEntity.ok(applications);
    }
}