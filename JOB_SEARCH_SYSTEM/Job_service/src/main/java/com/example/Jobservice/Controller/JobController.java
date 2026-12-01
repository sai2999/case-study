package com.example.Jobservice.Controller;

import com.example.Jobservice.Entity.Job;
import com.example.Jobservice.Service.JobService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private static final Logger log =
            LoggerFactory.getLogger(JobController.class);

    @Autowired
    private JobService jobService;

    // Create Job
    @PostMapping
    public Job createJob(@RequestBody Job job) {

        log.info("Received request to create job with title: {}",
                job.getJobTitle());

        return jobService.createJob(job);
    }

    // Get Job By Id
    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Long id) {

        log.info("Received request to fetch job with ID: {}", id);

        return jobService.getJobById(id);
    }

    // Get All Jobs
    @GetMapping
    public List<Job> getAllJobs() {

        log.info("Received request to fetch all jobs");

        return jobService.getAllJobs();
    }

    // Update Job
    @PutMapping("/{id}")
    public Job updateJob(
            @PathVariable Long id,
            @RequestBody Job job) {

        log.info("Received request to update job with ID: {}", id);

        return jobService.updateJob(id, job);
    }

    // Get Jobs By Employer Id
    @GetMapping("/employer/{employerId}")
    public List<Job> getJobsByEmployerId(
            @PathVariable Long employerId) {

        log.info("Received request to fetch jobs for Employer ID: {}",
                employerId);

        return jobService.getJobsByEmployerId(employerId);
    }

    // Delete Job
    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id) {

        log.info("Received request to delete job with ID: {}", id);

        jobService.deleteJob(id);

        return "Job deleted successfully";
    }

    // Search Job By Title
    @GetMapping("/search")
    public List<Job> searchJob(
            @RequestParam String title) {

        log.info("Received request to search jobs by title: {}",
                title);

        return jobService.searchJob(title);
    }

    // Search Job By Skills
    @GetMapping("/skills")
    public List<Job> searchBySkills(
            @RequestParam String skills) {

        log.info("Received request to search jobs by skills: {}",
                skills);

        return jobService.searchBySkills(skills);
    }

    // Search Job By Company
    @GetMapping("/company")
    public List<Job> searchByCompany(
            @RequestParam String company) {

        log.info("Received request to search jobs by company: {}",
                company);

        return jobService.searchByCompany(company);
    }

    // Search Job By Location
    @GetMapping("/location")
    public List<Job> searchByLocation(
            @RequestParam String location) {

        log.info("Received request to search jobs by location: {}",
                location);

        return jobService.searchByLocation(location);
    }
}