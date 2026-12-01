package com.example.AuthService.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.AuthService.Dto.AuthResponse;
import com.example.AuthService.Dto.EmployerDto;
import com.example.AuthService.Dto.JobSeekerDto;
import com.example.AuthService.Dto.LoginRequest;
import com.example.AuthService.Dto.RegisterRequest;
import com.example.AuthService.Entity.User;
import com.example.AuthService.Exception.EmailAlreadyExistsException;
import com.example.AuthService.Exception.ResourceNotFoundException;
import com.example.AuthService.Feign.EmployerServiceClient;
import com.example.AuthService.Feign.JobSeekerServiceClient;
import com.example.AuthService.Repository.UserRepository;
import com.example.AuthService.Security.JwtService;

@Service
public class AuthService {

    private static final Logger logger =
            LoggerFactory.getLogger(AuthService.class);

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private JwtService jwtService;
    private EmployerServiceClient employerServiceClient;
    private JobSeekerServiceClient jobSeekerServiceClient;

    @Autowired
    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService,
                       EmployerServiceClient employerServiceClient,
                       JobSeekerServiceClient jobSeekerServiceClient) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.employerServiceClient = employerServiceClient;
        this.jobSeekerServiceClient = jobSeekerServiceClient;
    }

    public AuthResponse register(RegisterRequest request) {

        logger.info("Registration request received for email: {}",
                request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {

            logger.warn("Registration failed. Email already exists: {}",
                    request.getEmail());

            throw new EmailAlreadyExistsException(
                    "Email already exists");
        }

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        user = userRepository.save(user);

        logger.info("User saved successfully with email: {}",
                user.getEmail());

        AuthResponse response = new AuthResponse();

        if ("JOBSEEKER".equalsIgnoreCase(user.getRole().name())) {

            logger.info("Creating JobSeeker profile for email: {}",
                    user.getEmail());

            JobSeekerDto dto = new JobSeekerDto();

            dto.setJobseekerName(request.getFullName());
            dto.setEmail(request.getEmail());
            dto.setContactNo(request.getContactNo());
            dto.setAddress(request.getAddress());
            dto.setSkillSet(request.getSkillSet());

            JobSeekerDto savedJobSeeker =
                    jobSeekerServiceClient.createJobSeeker(dto);

            user.setJobSeekerId(
                    savedJobSeeker.getJobseekerId());

            userRepository.save(user);

            response.setJobSeekerId(
                    savedJobSeeker.getJobseekerId());

            logger.info("JobSeeker created successfully. Id: {}",
                    savedJobSeeker.getJobseekerId());
        }

        if ("EMPLOYER".equalsIgnoreCase(user.getRole().name())) {

            logger.info("Creating Employer profile for email: {}",
                    user.getEmail());

            EmployerDto dto = new EmployerDto();

            dto.setOrganizationName(request.getOrganization());
            dto.setEmail(request.getEmail());
            dto.setContactNo(request.getContactNo());
            dto.setAddress(request.getAddress());

            EmployerDto savedEmployer =
                    employerServiceClient.createEmployer(dto);

            user.setEmployerId(
                    savedEmployer.getEmployerId());

            userRepository.save(user);

            response.setEmployerId(
                    savedEmployer.getEmployerId());

            logger.info("Employer created successfully. Id: {}",
                    savedEmployer.getEmployerId());
        }

        String token = jwtService.generateToken(user);

        logger.info("JWT token generated for user: {}",
                user.getEmail());

        response.setToken(token);
        response.setEmail(user.getEmail());
        response.setRole(user.getRole().name());

        logger.info("Registration completed successfully for email: {}",
                user.getEmail());

        return response;
    }

    public AuthResponse login(LoginRequest request) {

        logger.info("Login request received for email: {}",
                request.getEmail());

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() -> {

                    logger.warn("User not found: {}",
                            request.getEmail());

                    return new ResourceNotFoundException(
                            "User not found");
                });

        boolean isValid = passwordEncoder.matches(
                request.getPassword(),
                user.getPassword());

        if (!isValid) {

            logger.warn("Invalid credentials for email: {}",
                    request.getEmail());

            throw new ResourceNotFoundException(
                    "Invalid Credentials");
        }

        String token = jwtService.generateToken(user);

        logger.info("Login successful for email: {}",
                user.getEmail());

        AuthResponse response = new AuthResponse();

        response.setToken(token);
        response.setEmail(user.getEmail());
        response.setRole(user.getRole().name());

        if ("EMPLOYER".equalsIgnoreCase(user.getRole().name())) {

            response.setEmployerId(user.getEmployerId());

            logger.info("Employer id returned: {}",
                    user.getEmployerId());
        }

        if ("JOBSEEKER".equalsIgnoreCase(user.getRole().name())) {

            response.setJobSeekerId(user.getJobSeekerId());

            logger.info("JobSeeker id returned: {}",
                    user.getJobSeekerId());
        }

        return response;
    }

    public EmployerDto getEmployerById(Long employerId) {

        logger.info("Fetching Employer details for id: {}",
                employerId);

        EmployerDto employer =
                employerServiceClient.getEmployerById(
                        employerId);

        logger.info("Employer details fetched successfully for id: {}",
                employerId);

        return employer;
    }

    public JobSeekerDto getJobSeekerById(Long jobSeekerId) {

        logger.info("Fetching JobSeeker details for id: {}",
                jobSeekerId);

        JobSeekerDto jobSeeker =
                jobSeekerServiceClient.getJobSeekerById(
                        jobSeekerId);

        logger.info("JobSeeker details fetched successfully for id: {}",
                jobSeekerId);

        return jobSeeker;
    }
}