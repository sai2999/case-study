package com.example.Jobservice.Service;

import com.example.Jobservice.Entity.Job;
import com.example.Jobservice.Exception.JobNotFoundException;
import com.example.Jobservice.Repository.JobRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    private static final Logger log =
            LoggerFactory.getLogger(JobService.class);

    @Autowired
    private JobRepository jobRepository;

    // Create Job
    public Job createJob(Job job) {

        log.info("Creating job with title: {}", job.getJobTitle());

        Job savedJob = jobRepository.save(job);

        log.info("Job created successfully with ID: {}",
                savedJob.getJobId());

        return savedJob;
    }

    // Get Job By Id
    public Job getJobById(Long id) {

        log.info("Fetching job with ID: {}", id);

        return jobRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Job not found with ID: {}", id);
                    return new JobNotFoundException(
                            "Job not found with id: " + id);
                });
    }

    // Get All Jobs
    public List<Job> getAllJobs() {

        log.info("Fetching all jobs");

        return jobRepository.findAll();
    }

    // Update Job
    public Job updateJob(Long id, Job job) {

        log.info("Updating job with ID: {}", id);

        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Job not found for update. ID: {}", id);
                    return new JobNotFoundException(
                            "Job not found with id: " + id);
                });

        existingJob.setJobTitle(job.getJobTitle());
        existingJob.setLocation(job.getLocation());
        existingJob.setDescription(job.getDescription());
        existingJob.setExperience(job.getExperience());
        existingJob.setSalary(job.getSalary());
        existingJob.setNoticePeriod(job.getNoticePeriod());
        existingJob.setContactEmail(job.getContactEmail());
        existingJob.setStatus(job.getStatus());
        existingJob.setSkills(job.getSkills());
        existingJob.setCompany(job.getCompany());
        existingJob.setEmployerId(job.getEmployerId());

        Job updatedJob = jobRepository.save(existingJob);

        log.info("Job updated successfully with ID: {}", id);

        return updatedJob;
    }

    // Get Jobs By Employer Id
    public List<Job> getJobsByEmployerId(Long employerId) {

        log.info("Fetching jobs for Employer ID: {}", employerId);

        return jobRepository.findByEmployerId(employerId);
    }

    // Delete Job
    public void deleteJob(Long id) {

        log.info("Deleting job with ID: {}", id);

        Job job = jobRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Job not found for deletion. ID: {}", id);
                    return new JobNotFoundException(
                            "Job not found with id: " + id);
                });

        jobRepository.delete(job);

        log.info("Job deleted successfully with ID: {}", id);
    }

    // Search Job By Title
    public List<Job> searchJob(String title) {

        log.info("Searching jobs with title: {}", title);

        return jobRepository
                .findByJobTitleContainingIgnoreCase(title);
    }

    // Search Job By Skills
    public List<Job> searchBySkills(String skills) {

        log.info("Searching jobs with skills: {}", skills);

        return jobRepository
                .findBySkillsContainingIgnoreCase(skills);
    }

    // Search Job By Company
    public List<Job> searchByCompany(String company) {

        log.info("Searching jobs with company: {}", company);

        return jobRepository
                .findByCompanyContainingIgnoreCase(company);
    }

    // Search Job By Location
    public List<Job> searchByLocation(String location) {

        log.info("Searching jobs with location: {}", location);

        return jobRepository
                .findByLocationContainingIgnoreCase(location);
    }
}