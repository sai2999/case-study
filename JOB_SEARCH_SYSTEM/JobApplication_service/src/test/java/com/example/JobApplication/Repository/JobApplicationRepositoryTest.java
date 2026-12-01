package com.example.JobApplication.Repository;

import com.example.JobApplication.Entity.JobApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class JobApplicationRepositoryTest {

    @Autowired
    private JobApplicationRepository repository;

    @Test
    void testFindByJobId() {

        JobApplication application = new JobApplication();
        application.setJobId(101L);
        application.setJobSeekerId(201L);
        application.setApplicationStatus("APPLIED");
        application.setAppliedDate(LocalDate.now());

        repository.save(application);

        List<JobApplication> result = repository.findByJobId(101L);

        assertFalse(result.isEmpty());
        assertEquals(101L, result.get(0).getJobId());
    }

    @Test
    void testFindByJobSeekerId() {

        JobApplication application = new JobApplication();
        application.setJobId(102L);
        application.setJobSeekerId(202L);
        application.setApplicationStatus("APPLIED");
        application.setAppliedDate(LocalDate.now());

        repository.save(application);

        List<JobApplication> result =
                repository.findByJobSeekerId(202L);

        assertFalse(result.isEmpty());
        assertEquals(202L, result.get(0).getJobSeekerId());
    }

    @Test
    void testFindByJobId_NoRecordsFound() {

        List<JobApplication> result =
                repository.findByJobId(99999L);

        assertTrue(result.isEmpty());
    }

    @Test
    void testFindByJobSeekerId_NoRecordsFound() {

        List<JobApplication> result =
                repository.findByJobSeekerId(99999L);

        assertTrue(result.isEmpty());
    }
}
