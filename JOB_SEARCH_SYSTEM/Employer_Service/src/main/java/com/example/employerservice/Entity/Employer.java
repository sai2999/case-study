package com.example.employerservice.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "employer")
public class Employer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employerId;

    @NotBlank(message = "Organization Name is required")
    @Size(min = 2, max = 100,
            message = "Organization Name must be between 2 and 100 characters")
    private String organizationName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Contact Number is required")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Contact Number must contain exactly 10 digits")
    private String contactNo;

    @NotBlank(message = "Address is required")
    private String address;

    @Column(name = "employername")
    @NotBlank(message = "Employer Name is required")
    @Size(min = 2, max = 50,
            message = "Employer Name must be between 2 and 50 characters")
    private String employerName;

    // Default Constructor
    public Employer() {
    }

    // Getters and Setters

    public Long getEmployerId() {
        return employerId;
    }

    public void setEmployerId(Long employerId) {
        this.employerId = employerId;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmployerName() {
        return employerName;
    }

    public void setEmployerName(String employerName) {
        this.employerName = employerName;
    }
}