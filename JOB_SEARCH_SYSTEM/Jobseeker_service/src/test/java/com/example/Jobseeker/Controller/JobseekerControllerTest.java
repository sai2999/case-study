package com.example.Jobseeker.Controller;


import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.Jobseeker.Entity.Jobseeker;
import com.example.Jobseeker.Service.JobseekerService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(JobseekerController.class)
class JobseekerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private JobseekerService jobseekerService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetJobseekerById() throws Exception {

        Jobseeker jobseeker = new Jobseeker();
        jobseeker.setJobseekerId(1L);

        when(jobseekerService.getJobseekerById(1L))
                .thenReturn(jobseeker);

        mockMvc.perform(get("/jobseekers/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testAddJobseeker() throws Exception {

        Jobseeker jobseeker = new Jobseeker();
        jobseeker.setJobseekerId(1L);

        when(jobseekerService.addJobseeker(jobseeker))
                .thenReturn(jobseeker);

        mockMvc.perform(post("/jobseekers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(jobseeker)))
                .andExpect(status().isCreated());
    }

    @Test
    void testGetAllJobseekers() throws Exception {

        mockMvc.perform(get("/jobseekers"))
                .andExpect(status().isOk());
    }

    @Test
    void testLogin() throws Exception {

        when(jobseekerService.login(
                "test@gmail.com",
                "password"))
                .thenReturn("Login Successful");

        mockMvc.perform(post(
                "/jobseekers/login?email=test@gmail.com&password=password"))
                .andExpect(status().isOk());
    }
}
