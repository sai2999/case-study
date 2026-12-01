package com.example.Jobservice.Controller;



import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.Jobservice.Entity.Job;
import com.example.Jobservice.Service.JobService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(JobController.class)
class JobControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private JobService jobService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateJob() throws Exception {

        Job job = new Job();

        when(jobService.createJob(job))
                .thenReturn(job);

        mockMvc.perform(post("/jobs")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(job)))
                .andExpect(status().isOk());
    }

    @Test
    void testGetJobById() throws Exception {

        Job job = new Job();

        when(jobService.getJobById(1L))
                .thenReturn(job);

        mockMvc.perform(get("/jobs/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAllJobs() throws Exception {

        mockMvc.perform(get("/jobs"))
                .andExpect(status().isOk());
    }

    @Test
    void testSearchJob() throws Exception {

        mockMvc.perform(get("/jobs/search")
                .param("title", "Java"))
                .andExpect(status().isOk());
    }

    @Test
    void testSearchBySkills() throws Exception {

        mockMvc.perform(get("/jobs/skills")
                .param("skills", "Java"))
                .andExpect(status().isOk());
    }

    @Test
    void testSearchByCompany() throws Exception {

        mockMvc.perform(get("/jobs/company")
                .param("company", "TCS"))
                .andExpect(status().isOk());
    }

    @Test
    void testSearchByLocation() throws Exception {

        mockMvc.perform(get("/jobs/location")
                .param("location", "Hyderabad"))
                .andExpect(status().isOk());
    }
}
