package com.example.employerservice.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class MessageDto {

    private Long messageId;

    @NotBlank(message = "Description is required")
    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;

    @NotNull(message = "Job Seeker Id is required")
    @Positive(message = "Job Seeker Id must be positive")
    private Long jobseekerId;

    @NotNull(message = "Employer Id is required")
    @Positive(message = "Employer Id must be positive")
    private Long employerId;

    @NotNull(message = "Job Id is required")
    @Positive(message = "Job Id must be positive")
    private Long jobId;

  /*  @NotNull(message = "Message Date is required")
    @PastOrPresent(message = "Message Date cannot be in the future")
    private LocalDateTime messageDate;  */

    // Constructors

    public MessageDto() {
    }

    // Getters and Setters

    public Long getMessageId() {
        return messageId;
    }

    public void setMessageId(Long messageId) {
        this.messageId = messageId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getJobseekerId() {
        return jobseekerId;
    }

    public void setJobseekerId(Long jobseekerId) {
        this.jobseekerId = jobseekerId;
    }

    public Long getEmployerId() {
        return employerId;
    }

    public void setEmployerId(Long employerId) {
        this.employerId = employerId;
    }

    public Long getJobId() {
        return jobId;
    }

    public void setJobId(Long jobId) {
        this.jobId = jobId;
    }

   /* public LocalDateTime getMessageDate() {
        return messageDate;
    }

    public void setMessageDate(LocalDateTime messageDate) {
        this.messageDate = messageDate;
    }*/
}