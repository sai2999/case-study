package com.example.Jobseeker.Repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.example.Jobseeker.Entity.Jobseeker;

@DataJpaTest
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE)
class JobseekerRepositoryTest {

    @Autowired
    private JobseekerRepository repository;

    @Test
    void testSaveJobseeker() {

        Jobseeker jobseeker = new Jobseeker();
        jobseeker.setJobseekerName("John");
        jobseeker.setEmail("john@gmail.com");
        jobseeker.setPassword("admin123");
        jobseeker.setContactNo("9876543210");
        jobseeker.setSkillSet("Java");
        jobseeker.setAddress("Hyderabad");

        Jobseeker saved = repository.save(jobseeker);

        assertNotNull(saved);
    }

    @Test
    void testFindByEmail() {

        Jobseeker jobseeker = new Jobseeker();
        jobseeker.setJobseekerName("Ravi");
        jobseeker.setEmail("ravi@gmail.com");
        jobseeker.setPassword("admin123");
        jobseeker.setContactNo("9999999999");
        jobseeker.setSkillSet("Spring Boot");
        jobseeker.setAddress("Bangalore");

        repository.save(jobseeker);

        Optional<Jobseeker> result =
                repository.findByEmail("ravi@gmail.com");

        assertTrue(result.isPresent());
        assertEquals("ravi@gmail.com", result.get().getEmail());
    }

    @Test
    void testExistsByEmail() {

        Jobseeker jobseeker = new Jobseeker();
        jobseeker.setJobseekerName("Kumar");
        jobseeker.setEmail("kumar@gmail.com");
        jobseeker.setPassword("admin123");
        jobseeker.setContactNo("8888888888");
        jobseeker.setSkillSet("Java");
        jobseeker.setAddress("Chennai");

        repository.save(jobseeker);

        boolean exists =
                repository.existsByEmail("kumar@gmail.com");

        assertTrue(exists);
    }

    @Test
    void testFindBySkillSetContainingIgnoreCase() {

        Jobseeker jobseeker = new Jobseeker();
        jobseeker.setJobseekerName("David");
        jobseeker.setEmail("david@gmail.com");
        jobseeker.setPassword("admin123");
        jobseeker.setContactNo("7777777777");
        jobseeker.setSkillSet("Java Spring Boot");
        jobseeker.setAddress("Hyderabad");

        repository.save(jobseeker);

        List<Jobseeker> result =
                repository.findBySkillSetContainingIgnoreCase("java");

        assertFalse(result.isEmpty());
    }
}