package com.example.JobApplication.Controller;

import com.example.JobApplication.Entity.JobApplication;
import com.example.JobApplication.Service.JobApplicationService;
import com.example.JobApplication.dto.ApplyJobRequestDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(JobApplicationController.class)
class JobApplicationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private JobApplicationService service;

    @Autowired
    private ObjectMapper objectMapper;

    private JobApplication application;

    @BeforeEach
    void setUp() {

        application = new JobApplication();
        application.setApplicationId(1L);
        application.setJobId(101L);
        application.setJobSeekerId(201L);
        application.setApplicationStatus("APPLIED");
    }

    @Test
    void testApplyJob() throws Exception {

        ApplyJobRequestDTO request = new ApplyJobRequestDTO();
        request.setJobId(101L);
        request.setJobSeekerId(201L);

        Mockito.when(service.applyJob(101L, 201L))
                .thenReturn(application);

        mockMvc.perform(post("/applications/apply")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.applicationId").value(1))
                .andExpect(jsonPath("$.applicationStatus").value("APPLIED"));
    }

    @Test
    void testGetAllApplications() throws Exception {

        List<JobApplication> applications = Arrays.asList(application);

        Mockito.when(service.viewApplications())
                .thenReturn(applications);

        mockMvc.perform(get("/applications"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].applicationId").value(1));
    }

    @Test
    void testGetApplicationById() throws Exception {

        Mockito.when(service.getApplicationById(1L))
                .thenReturn(application);

        mockMvc.perform(get("/applications/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.applicationId").value(1))
                .andExpect(jsonPath("$.applicationStatus").value("APPLIED"));
    }

    @Test
    void testGetApplicationsByJobId() throws Exception {

        Mockito.when(service.getApplicationsByJobId(101L))
                .thenReturn(List.of(application));

        mockMvc.perform(get("/applications/job/101"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].jobId").value(101));
    }

    @Test
    void testGetApplicationsByJobSeekerId() throws Exception {

        Mockito.when(service.getApplicationsByJobSeekerId(201L))
                .thenReturn(List.of(application));

        mockMvc.perform(get("/applications/jobseeker/201"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].jobSeekerId").value(201));
    }

    @Test
    void testUpdateApplicationStatus() throws Exception {

        application.setApplicationStatus("SHORTLISTED");

        Mockito.when(service.updateApplicationStatus(anyLong(), anyString()))
                .thenReturn(application);

        mockMvc.perform(put("/applications/1")
                .param("status", "SHORTLISTED"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.applicationStatus")
                        .value("SHORTLISTED"));
    }

    @Test
    void testDeleteApplication() throws Exception {

        Mockito.doNothing()
                .when(service)
                .deleteApplication(1L);

        mockMvc.perform(delete("/applications/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Application deleted successfully"));
    }
}