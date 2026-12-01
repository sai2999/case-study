package com.example.Jobservice.Service;



import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.Optional;

import com.example.Jobservice.Entity.Job;
import com.example.Jobservice.Repository.JobRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class JobServiceTest {

    @Mock
    private JobRepository jobRepository;

    @InjectMocks
    private JobService jobService;

    @Test
    void testCreateJob() {

        Job job = new Job();

        when(jobRepository.save(job))
                .thenReturn(job);

        Job saved = jobService.createJob(job);

        assertNotNull(saved);
    }

    @Test
    void testGetAllJobs() {

        when(jobRepository.findAll())
                .thenReturn(Arrays.asList(
                        new Job(),
                        new Job()));

        assertEquals(2,
                jobService.getAllJobs().size());
    }

    @Test
    void testGetJobById() {

        Job job = new Job();

        when(jobRepository.findById(1L))
                .thenReturn(Optional.of(job));

        assertNotNull(jobService.getJobById(1L));
    }
}