package com.example.Jobseeker.dto;



public class ApplyJobRequest {

    private Long jobId;
    private Long jobSeekerId;

    public ApplyJobRequest() {
    }

    public ApplyJobRequest(Long jobId, Long jobSeekerId) {
        this.jobId = jobId;
        this.jobSeekerId = jobSeekerId;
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
}