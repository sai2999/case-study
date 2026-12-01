package com.example.employerservice.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

public class JobApplicationDto {

    private Long applicationId;

    @NotNull(message = "Job Id is required")
    @Positive(message = "Job Id must be positive")
    private Long jobId;

    @NotNull(message = "Job Seeker Id is required")
    @Positive(message = "Job Seeker Id must be positive")
    private Long jobSeekerId;

    @NotBlank(message = "Application Status is required")
    private String applicationStatus;

    @NotNull(message = "Applied Date is required")
    @PastOrPresent(message = "Applied Date cannot be in the future")
    private LocalDate appliedDate;

    @NotNull(message = "Employer Id is required")
    @Positive(message = "Employer Id must be positive")
    private Long employerId;

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public Long getJobId() {
        return jobId;
    }

    public void setJobId(Long jobId) {
        this.jobId = jobId;
    }

    public Long getJobSeekerId() {
        return jobSeekerId;
    }

    public void setJobSeekerId(Long jobSeekerId) {
        this.jobSeekerId = jobSeekerId;
    }

    public String getApplicationStatus() {
        return applicationStatus;
    }

    public void setApplicationStatus(String applicationStatus) {
        this.applicationStatus = applicationStatus;
    }

    public LocalDate getAppliedDate() {
        return appliedDate;
    }

    public void setAppliedDate(LocalDate appliedDate) {
        this.appliedDate = appliedDate;
    }

    public Long getEmployerId() {
        return employerId;
    }

    public void setEmployerId(Long employerId) {
        this.employerId = employerId;
    }
}