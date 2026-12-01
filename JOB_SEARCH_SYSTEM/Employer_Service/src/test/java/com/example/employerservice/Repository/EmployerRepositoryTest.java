package com.example.employerservice.Repository;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.example.employerservice.Entity.Employer;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE)
class EmployerRepositoryTest {

    @Autowired
    private EmployerRepository employerRepository;

    @Test
    void testSaveEmployer() {

        Employer employer = new Employer();

        employer.setOrganizationName("ABC Technologies");
        employer.setEmail("abc@gmail.com");
        employer.setContactNo("9876543210");
        employer.setAddress("Hyderabad");

        Employer savedEmployer =
                employerRepository.save(employer);

        assertNotNull(savedEmployer);
        assertNotNull(savedEmployer.getEmployerId());
    }
}