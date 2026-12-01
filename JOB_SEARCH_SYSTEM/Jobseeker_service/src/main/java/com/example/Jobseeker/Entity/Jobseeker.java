package com.example.Jobseeker.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "jobseekers")
public class Jobseeker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long jobseekerId;

    @Column(nullable = false)
    private String jobseekerName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    private String contactNo;

    private String skillSet;

    private String address;

    public Jobseeker() {
    }

    public Jobseeker(Long jobseekerId, String jobseekerName,
                     String email, String password,
                     String contactNo, String skillSet,
                     String address) {
        this.jobseekerId = jobseekerId;
        this.jobseekerName = jobseekerName;
        this.email = email;
        this.password = password;
        this.contactNo = contactNo;
        this.skillSet = skillSet;
        this.address = address;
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