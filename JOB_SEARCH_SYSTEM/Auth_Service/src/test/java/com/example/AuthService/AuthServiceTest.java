package com.example.AuthService;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.example.AuthService.Dto.*;
import com.example.AuthService.Entity.User;
import com.example.AuthService.Enums.Role;
import com.example.AuthService.Exception.EmailAlreadyExistsException;
import com.example.AuthService.Exception.ResourceNotFoundException;
import com.example.AuthService.Feign.EmployerServiceClient;
import com.example.AuthService.Feign.JobSeekerServiceClient;
import com.example.AuthService.Repository.UserRepository;
import com.example.AuthService.Security.JwtService;
import com.example.AuthService.service.AuthService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @Mock
    private EmployerServiceClient employerServiceClient;

    @Mock
    private JobSeekerServiceClient jobSeekerServiceClient;

    @InjectMocks
    private AuthService authService;

    @Test
    void registerJobSeekerSuccess() {

        RegisterRequest request = new RegisterRequest();
        request.setFullName("John");
        request.setEmail("john@gmail.com");
        request.setPassword("123");
        request.setRole(Role.JOBSEEKER);

        when(userRepository.existsByEmail(request.getEmail()))
                .thenReturn(false);

        when(passwordEncoder.encode("123"))
                .thenReturn("encoded123");

        User savedUser = new User();
        savedUser.setEmail(request.getEmail());
        savedUser.setRole(Role.JOBSEEKER);

        when(userRepository.save(any(User.class)))
                .thenReturn(savedUser);

        JobSeekerDto jobSeekerDto = new JobSeekerDto();
        jobSeekerDto.setJobseekerId(1L);

        when(jobSeekerServiceClient.createJobSeeker(any(JobSeekerDto.class)))
                .thenReturn(jobSeekerDto);

        when(jwtService.generateToken(any(User.class)))
                .thenReturn("jwt-token");

        AuthResponse response = authService.register(request);

        assertNotNull(response);
        assertEquals("jwt-token", response.getToken());
        assertEquals(1L, response.getJobSeekerId());
    }

    @Test
    void registerEmployerSuccess() {

        RegisterRequest request = new RegisterRequest();
        request.setFullName("ABC");
        request.setEmail("abc@gmail.com");
        request.setPassword("123");
        request.setRole(Role.EMPLOYER);

        when(userRepository.existsByEmail(request.getEmail()))
                .thenReturn(false);

        when(passwordEncoder.encode(anyString()))
                .thenReturn("encoded");

        User savedUser = new User();
        savedUser.setEmail(request.getEmail());
        savedUser.setRole(Role.EMPLOYER);

        when(userRepository.save(any(User.class)))
                .thenReturn(savedUser);

        EmployerDto employerDto = new EmployerDto();
        employerDto.setEmployerId(10L);

        when(employerServiceClient.createEmployer(any(EmployerDto.class)))
                .thenReturn(employerDto);

        when(jwtService.generateToken(any(User.class)))
                .thenReturn("jwt-token");

        AuthResponse response = authService.register(request);

        assertNotNull(response);
        assertEquals("jwt-token", response.getToken());
        assertEquals(10L, response.getEmployerId());
    }

    @Test
    void registerEmailAlreadyExists() {

        RegisterRequest request = new RegisterRequest();
        request.setEmail("john@gmail.com");

        when(userRepository.existsByEmail("john@gmail.com"))
                .thenReturn(true);

        assertThrows(
                EmailAlreadyExistsException.class,
                () -> authService.register(request));
    }

    @Test
    void loginSuccess() {

        LoginRequest request = new LoginRequest();
        request.setEmail("john@gmail.com");
        request.setPassword("123");

        User user = new User();
        user.setEmail("john@gmail.com");
        user.setPassword("encoded");
        user.setRole(Role.JOBSEEKER);
        user.setJobSeekerId(1L);

        when(userRepository.findByEmail("john@gmail.com"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches("123", "encoded"))
                .thenReturn(true);

        when(jwtService.generateToken(user))
                .thenReturn("jwt-token");

        AuthResponse response = authService.login(request);

        assertNotNull(response);
        assertEquals("jwt-token", response.getToken());
        assertEquals(1L, response.getJobSeekerId());
    }

    @Test
    void loginInvalidPassword() {

        LoginRequest request = new LoginRequest();
        request.setEmail("john@gmail.com");
        request.setPassword("wrong");

        User user = new User();
        user.setEmail("john@gmail.com");
        user.setPassword("encoded");

        when(userRepository.findByEmail("john@gmail.com"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(anyString(), anyString()))
                .thenReturn(false);

        assertThrows(
                ResourceNotFoundException.class,
                () -> authService.login(request));
    }

    @Test
    void getEmployerById() {

        EmployerDto employer = new EmployerDto();
        employer.setEmployerId(1L);
        employer.setOrganizationName("ABC Technologies");

        when(employerServiceClient.getEmployerById(1L))
                .thenReturn(employer);

        EmployerDto result =
                authService.getEmployerById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getEmployerId());
        assertEquals("ABC Technologies",
                result.getOrganizationName());
    }

    @Test
    void getJobSeekerById() {

        JobSeekerDto jobSeeker = new JobSeekerDto();
        jobSeeker.setJobseekerId(1L);
        jobSeeker.setJobseekerName("John");

        when(jobSeekerServiceClient.getJobSeekerById(1L))
                .thenReturn(jobSeeker);

        JobSeekerDto result =
                authService.getJobSeekerById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getJobseekerId());
        assertEquals("John",
                result.getJobseekerName());
    }
}