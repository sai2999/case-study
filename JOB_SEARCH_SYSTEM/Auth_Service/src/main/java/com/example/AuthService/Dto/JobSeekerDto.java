package com.example.AuthService.Dto;



public class JobSeekerDto {

    private Long jobseekerId;
    private String jobseekerName;
    private String email;
    private String password;
    private String contactNo;
    private String skillSet;
    private String address;

    public JobSeekerDto() {
    }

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public String getSkillSet() {
        return skillSet;
    }

    public void setSkillSet(String skillSet) {
        this.skillSet = skillSet;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
