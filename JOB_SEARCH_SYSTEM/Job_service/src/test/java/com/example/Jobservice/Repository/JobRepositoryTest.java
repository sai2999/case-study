package com.example.Jobservice.Repository;



import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import com.example.Jobservice.Entity.Job;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE)
class JobRepositoryTest {

    @Autowired
    private JobRepository repository;

    @Test
    void testSaveJob() {

        Job job = new Job();
        job.setJobTitle("Java Developer");
        job.setCompany("TCS");
        job.setLocation("Hyderabad");
        job.setSkills("Java Spring Boot");
        job.setEmployerId(1L);

        Job saved = repository.save(job);

        assertNotNull(saved);
    }

    @Test
    void testFindByJobTitleContainingIgnoreCase() {

        Job job = new Job();
        job.setJobTitle("Java Developer");
        job.setCompany("Infosys");
        job.setLocation("Bangalore");
        job.setSkills("Java");
        job.setEmployerId(1L);

        repository.save(job);

        List<Job> result =
                repository.findByJobTitleContainingIgnoreCase("java");

        assertFalse(result.isEmpty());
    }

    @Test
    void testFindBySkillsContainingIgnoreCase() {

        Job job = new Job();
        job.setJobTitle("Spring Developer");
        job.setCompany("Wipro");
        job.setLocation("Chennai");
        job.setSkills("Java Spring Boot");
        job.setEmployerId(2L);

        repository.save(job);

        List<Job> result =
                repository.findBySkillsContainingIgnoreCase("spring");

        assertFalse(result.isEmpty());
    }

    @Test
    void testFindByCompanyContainingIgnoreCase() {

        Job job = new Job();
        job.setJobTitle("Backend Developer");
        job.setCompany("Capgemini");
        job.setLocation("Hyderabad");
        job.setSkills("Java");
        job.setEmployerId(3L);

        repository.save(job);

        List<Job> result =
                repository.findByCompanyContainingIgnoreCase("capgemini");

        assertFalse(result.isEmpty());
    }

    @Test
    void testFindByLocationContainingIgnoreCase() {

        Job job = new Job();
        job.setJobTitle("Full Stack Developer");
        job.setCompany("Accenture");
        job.setLocation("Pune");
        job.setSkills("Java React");
        job.setEmployerId(4L);

        repository.save(job);

        List<Job> result =
                repository.findByLocationContainingIgnoreCase("pune");

        assertFalse(result.isEmpty());
    }

    @Test
    void testFindByEmployerId() {

        Job job = new Job();
        job.setJobTitle("Developer");
        job.setCompany("IBM");
        job.setLocation("Mumbai");
        job.setSkills("Java");
        job.setEmployerId(101L);

        repository.save(job);

        List<Job> result =
                repository.findByEmployerId(101L);

        assertFalse(result.isEmpty());
    }
}
