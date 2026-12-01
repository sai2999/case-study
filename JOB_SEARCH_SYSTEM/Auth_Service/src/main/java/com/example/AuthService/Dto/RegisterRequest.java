package com.example.AuthService.Dto;

import com.example.AuthService.Enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

    @NotBlank(message = "Full name is required")
    @Size(min = 3, max = 50,
            message = "Full name must be between 3 and 50 characters")
    private String fullName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 20,
            message = "Password must be between 8 and 20 characters")
    private String password;

    @NotNull(message = "Role is required")
    private Role role;

    @NotBlank(message = "Contact number is required")
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Contact number must be a valid 10-digit mobile number")
    private String contactNo;

    @NotBlank(message = "Address is required")
    @Size(min = 5, max = 255,
            message = "Address must be between 5 and 255 characters")
    private String address;

    @NotBlank(message = "Organization is required")
    @Size(min = 2, max = 100,
            message = "Organization must be between 2 and 100 characters")
    private String organization;

    @NotBlank(message = "Skill set is required")
    @Size(min = 2, max = 500,
            message = "Skill set must be between 2 and 500 characters")
    private String skillSet;

    public RegisterRequest() {
    }

    public RegisterRequest(String fullName,
                           String email,
                           String password,
                           Role role,
                           String contactNo,
                           String address,
                           String organization,
                           String skillSet) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.role = role;
        this.contactNo = contactNo;
        this.address = address;
        this.organization = organization;
        this.skillSet = skillSet;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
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

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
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

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    public String getSkillSet() {
        return skillSet;
    }

    public void setSkillSet(String skillSet) {
        this.skillSet = skillSet;
    }
}