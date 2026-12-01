package com.example.JobApplication.Service;

import com.example.JobApplication.Entity.JobApplication;
import com.example.JobApplication.Exception.ResourceNotFoundException;
import com.example.JobApplication.Feign.JobFeignClient;
import com.example.JobApplication.Repository.JobApplicationRepository;
import com.example.JobApplication.dto.JobDto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class JobApplicationService {

    private static final Logger log =
            LoggerFactory.getLogger(JobApplicationService.class);

    @Autowired
    private JobApplicationRepository repository;

    @Autowired
    private JobFeignClient jobFeignClient;
    
    

 // Apply Job
 // Apply Job
    public JobApplication applyJob(Long jobId,
                                   Long jobSeekerId) {

        log.info("Applying for Job ID: {} by JobSeeker ID: {}",
                jobId,
                jobSeekerId);

        // Check whether the user has already applied
        boolean alreadyApplied =
                repository.existsByJobIdAndJobSeekerId(
                        jobId,
                        jobSeekerId);

        log.info("alreadyApplied = {}", alreadyApplied);

        if (alreadyApplied) {

            log.error(
                    "User already applied. JobSeekerId={} JobId={}",
                    jobSeekerId,
                    jobId);

            throw new ResourceNotFoundException(
                    "Already applied for Job ID : " + jobId);
        }

        // Fetch Job Details from Job Service
        log.info("Calling Job Service for JobId={}", jobId);

        JobDto job = jobFeignClient.getJobById(jobId);

        log.info("Received response from Job Service");

        if (job == null) {

            log.error("Job not found with ID: {}", jobId);

            throw new ResourceNotFoundException(
                    "Job not found with ID : " + jobId);
        }

        // Create Application
        JobApplication application = new JobApplication();

        application.setJobId(jobId);
        application.setJobSeekerId(jobSeekerId);
        application.setApplicationStatus("APPLIED");
        application.setAppliedDate(LocalDate.now());

        log.info("Saving application");

        // Save Application
        JobApplication savedApplication =
                repository.save(application);

        log.info(
                "Application saved successfully. ApplicationId={}",
                savedApplication.getApplicationId());

        log.info(
                "Application submitted successfully. Application ID: {}",
                savedApplication.getApplicationId());

        return savedApplication;
    }
    // Get Application By Id
    public JobApplication getApplicationById(Long applicationId) {

        log.info("Fetching application with ID: {}", applicationId);

        return repository.findById(applicationId)
                .orElseThrow(() -> {
                    log.error("Application not found with ID: {}",
                            applicationId);

                    return new ResourceNotFoundException(
                            "Application not found with id: "
                                    + applicationId);
                });
    }

    // View All Applications
    public List<JobApplication> viewApplications() {

        log.info("Fetching all job applications");

        return repository.findAll();
    }

    // Get Applications By Job Id
    public List<JobApplication> getApplicationsByJobId(Long jobId) {

        log.info("Fetching applications for Job ID: {}", jobId);

        return repository.findByJobId(jobId);
    }

    // Get Applications By JobSeeker Id
    public List<JobApplication> getApplicationsByJobSeekerId(
            Long jobSeekerId) {

        log.info("Fetching applications for JobSeeker ID: {}",
                jobSeekerId);

        return repository.findByJobSeekerId(jobSeekerId);
    }

    // Update Application Status
    public JobApplication updateApplicationStatus(
            Long applicationId,
            String status) {

        log.info("Updating application status. Application ID: {}, Status: {}",
                applicationId, status);

        JobApplication application =
                getApplicationById(applicationId);

        application.setApplicationStatus(status);

        JobApplication updatedApplication =
                repository.save(application);

        log.info("Application status updated successfully. Application ID: {}",
                applicationId);

        return updatedApplication;
    }

    // Delete Application
    public void deleteApplication(Long applicationId) {

        log.info("Deleting application with ID: {}",
                applicationId);

        JobApplication application =
                getApplicationById(applicationId);

        repository.delete(application);

        log.info("Application deleted successfully. Application ID: {}",
                applicationId);
    }

    // Get Applications By Employer Id
    public List<JobApplication> getApplicationsByEmployerId(
            Long employerId) {

        log.info("Fetching applications for Employer ID: {}",
                employerId);

        return repository.findByEmployerId(employerId);
    }
}