package com.example.employerservice.Controller;



import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.employerservice.Entity.Employer;
import com.example.employerservice.Service.EmployerService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(EmployerController.class)
class EmployerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployerService employerService;

    @Test
    void testGetEmployerById() throws Exception {

        Employer employer = new Employer();
        employer.setEmployerId(1L);

        when(employerService.getEmployerById(1L))
                .thenReturn(employer);

        mockMvc.perform(get("/employers/1"))
                .andExpect(status().isOk());
    }
}