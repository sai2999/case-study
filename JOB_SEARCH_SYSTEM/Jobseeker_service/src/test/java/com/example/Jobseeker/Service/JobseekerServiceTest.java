package com.example.Jobseeker.Service;



import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.Optional;

import com.example.Jobseeker.Entity.Jobseeker;
import com.example.Jobseeker.Repository.JobseekerRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class JobseekerServiceTest {

    @Mock
    private JobseekerRepository repository;

    @InjectMocks
    private JobseekerService service;

    @Test
    void testGetJobseekerById() {

        Jobseeker jobseeker = new Jobseeker();
        jobseeker.setJobseekerId(1L);

        when(repository.findById(1L))
                .thenReturn(Optional.of(jobseeker));

        Jobseeker result =
                repository.findById(1L).get();

        assertNotNull(result);
    }
}
