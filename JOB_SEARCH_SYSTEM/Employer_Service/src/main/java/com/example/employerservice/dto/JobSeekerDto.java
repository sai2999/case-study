package com.example.employerservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class JobSeekerDto {

    private Long jobseekerId;

    @NotBlank(message = "Job Seeker Name is required")
    @Size(min = 3, max = 50,
            message = "Job Seeker Name must be between 3 and 50 characters")
    private String jobseekerName;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "Contact Number is required")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Contact Number must contain exactly 10 digits")
    private String contactNo;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid Email Format")
    private String email;

    @NotBlank(message = "Skill Set is required")
    private String skillSet;

    public Long getJobseekerId() {
        return jobseekerId;
    }

    public void setJobseekerId(Long jobseekerId) {
        this.jobseekerId = jobseekerId;
    }

    public String getJobseekerName() {
        return jobseekerName;
    }

    public void setJobseekerName(String jobseekerName) {
        this.jobseekerName = jobseekerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSkillSet() {
        return skillSet;
    }

    public void setSkillSet(String skillSet) {
        this.skillSet = skillSet;
    }
}