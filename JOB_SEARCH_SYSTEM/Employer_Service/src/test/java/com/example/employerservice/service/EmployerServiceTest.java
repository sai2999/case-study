package com.example.employerservice.service;



import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Optional;

import com.example.employerservice.Entity.Employer;
import com.example.employerservice.Exception.EmployerNotFoundException;
import com.example.employerservice.Repository.EmployerRepository;
import com.example.employerservice.Service.EmployerService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class EmployerServiceTest {

    @Mock
    private EmployerRepository employerRepository;

    @InjectMocks
    private EmployerService employerService;

    @Test
    void testSaveEmployer() {

        Employer employer = new Employer();
        employer.setEmployerId(1L);

        when(employerRepository.save(employer))
                .thenReturn(employer);

        Employer savedEmployer =
                employerService.saveEmployer(employer);

        assertNotNull(savedEmployer);
        assertEquals(1L, savedEmployer.getEmployerId());
    }

    @Test
    void testGetEmployerById() {

        Employer employer = new Employer();
        employer.setEmployerId(1L);

        when(employerRepository.findById(1L))
                .thenReturn(Optional.of(employer));

        Employer result =
                employerService.getEmployerById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getEmployerId());
    }

    @Test
    void testGetEmployerByIdNotFound() {

        when(employerRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                EmployerNotFoundException.class,
                () -> employerService.getEmployerById(1L));
    }

    @Test
    void testGetAllEmployers() {

        Employer e1 = new Employer();
        Employer e2 = new Employer();

        when(employerRepository.findAll())
                .thenReturn(Arrays.asList(e1, e2));

        assertEquals(
                2,
                employerService.getAllEmployers().size());
    }

    @Test
    void testDeleteEmployer() {

        Employer employer = new Employer();
        employer.setEmployerId(1L);

        when(employerRepository.findById(1L))
                .thenReturn(Optional.of(employer));

        employerService.deleteEmployer(1L);

        verify(employerRepository, times(1))
                .delete(employer);
    }
}