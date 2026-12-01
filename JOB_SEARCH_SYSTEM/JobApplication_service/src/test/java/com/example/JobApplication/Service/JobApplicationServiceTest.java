package com.example.JobApplication.Service;



import com.example.JobApplication.Entity.JobApplication;
import com.example.JobApplication.Exception.ResourceNotFoundException;
import com.example.JobApplication.Feign.JobFeignClient;
import com.example.JobApplication.Repository.JobApplicationRepository;
import com.example.JobApplication.dto.JobDto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JobApplicationServiceTest {

    @Mock
    private JobApplicationRepository repository;

    @Mock
    private JobFeignClient jobFeignClient;

    @InjectMocks
    private JobApplicationService service;

    private JobApplication application;

    @BeforeEach
    void setUp() {
        application = new JobApplication();
        application.setApplicationId(1L);
        application.setJobId(101L);
        application.setJobSeekerId(201L);
        application.setApplicationStatus("APPLIED");
    }

    @Test
    void testApplyJob() {

        JobDto jobDto = new JobDto();

        when(jobFeignClient.getJobById(101L))
                .thenReturn(jobDto);

        when(repository.save(any(JobApplication.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        JobApplication result =
                service.applyJob(101L, 201L);

        assertNotNull(result);
        assertEquals(101L, result.getJobId());
        assertEquals(201L, result.getJobSeekerId());
        assertEquals("APPLIED",
                result.getApplicationStatus());

        verify(jobFeignClient).getJobById(101L);
        verify(repository).save(any(JobApplication.class));
    }

    @Test
    void testApplyJob_JobNotFound() {

        when(jobFeignClient.getJobById(101L))
                .thenReturn(null);

        RuntimeException exception =
                assertThrows(RuntimeException.class,
                        () -> service.applyJob(101L, 201L));

        assertEquals("Job not found",
                exception.getMessage());
    }

    @Test
    void testGetApplicationById() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(application));

        JobApplication result =
                service.getApplicationById(1L);

        assertNotNull(result);
        assertEquals(1L,
                result.getApplicationId());
    }

    @Test
    void testGetApplicationById_NotFound() {

        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.getApplicationById(1L));
    }

    @Test
    void testViewApplications() {

        when(repository.findAll())
                .thenReturn(Arrays.asList(application));

        List<JobApplication> result =
                service.viewApplications();

        assertEquals(1, result.size());
    }

    @Test
    void testGetApplicationsByJobId() {

        when(repository.findByJobId(101L))
                .thenReturn(List.of(application));

        List<JobApplication> result =
                service.getApplicationsByJobId(101L);

        assertEquals(1, result.size());
        assertEquals(101L, result.get(0).getJobId());
    }

    @Test
    void testGetApplicationsByJobSeekerId() {

        when(repository.findByJobSeekerId(201L))
                .thenReturn(List.of(application));

        List<JobApplication> result =
                service.getApplicationsByJobSeekerId(201L);

        assertEquals(1, result.size());
        assertEquals(201L,
                result.get(0).getJobSeekerId());
    }

    @Test
    void testUpdateApplicationStatus() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(application));

        when(repository.save(any(JobApplication.class)))
                .thenReturn(application);

        JobApplication result =
                service.updateApplicationStatus(
                        1L,
                        "SHORTLISTED");

        assertEquals("SHORTLISTED",
                result.getApplicationStatus());

        verify(repository).save(application);
    }

    @Test
    void testDeleteApplication() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(application));

        doNothing().when(repository)
                .delete(application);

        service.deleteApplication(1L);

        verify(repository, times(1))
                .delete(application);
    }
}