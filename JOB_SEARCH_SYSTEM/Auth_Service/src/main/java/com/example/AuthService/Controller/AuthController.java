package com.example.AuthService.Controller;

import com.example.AuthService.Dto.AuthResponse;
import com.example.AuthService.Dto.EmployerDto;
import com.example.AuthService.Dto.JobSeekerDto;
import com.example.AuthService.Dto.LoginRequest;
import com.example.AuthService.Dto.RegisterRequest;
import com.example.AuthService.service.AuthService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger logger =
            LoggerFactory.getLogger(AuthController.class);

    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @RequestBody RegisterRequest request) {

        logger.info("Register request received for email: {}",
                request.getEmail());

        AuthResponse response = authService.register(request);

        logger.info("User registered successfully with email: {}",
                response.getEmail());

        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest request) {

        logger.info("Login request received for email: {}",
                request.getEmail());

        AuthResponse response = authService.login(request);

        logger.info("Login successful for email: {}",
                response.getEmail());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/employers/{id}")
    public EmployerDto getEmployerById(@PathVariable Long id) {

        logger.info("Fetching employer details for id: {}", id);

        EmployerDto employer = authService.getEmployerById(id);

        logger.info("Employer details fetched successfully for id: {}", id);

        return employer;
    }

    @GetMapping("/jobseekers/{id}")
    public JobSeekerDto getJobSeekerById(@PathVariable Long id) {

        logger.info("Fetching job seeker details for id: {}", id);

        JobSeekerDto jobSeeker = authService.getJobSeekerById(id);

        logger.info("Job seeker details fetched successfully for id: {}", id);

        return jobSeeker;
    }
}