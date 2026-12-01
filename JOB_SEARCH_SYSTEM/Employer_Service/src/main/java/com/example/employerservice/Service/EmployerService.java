package com.example.employerservice.Service;

import com.example.employerservice.Entity.Employer;
import com.example.employerservice.Exception.EmployerNotFoundException;
import com.example.employerservice.Feign.JobApplicationFeignClient;
import com.example.employerservice.Feign.JobFeignClient;
import com.example.employerservice.Feign.JobSeekerFeignClient;
import com.example.employerservice.Feign.MessageFeignClient;
import com.example.employerservice.Repository.EmployerRepository;
import com.example.employerservice.dto.JobApplicationDto;
import com.example.employerservice.dto.JobDto;
import com.example.employerservice.dto.JobSeekerDto;
import com.example.employerservice.dto.MessageDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class EmployerService {
	
	
	private static final Logger log =
            LoggerFactory.getLogger(EmployerService.class);


    @Autowired
    private EmployerRepository employerRepository;

    @Autowired
    private JobFeignClient jobFeignClient;

    @Autowired
    private JobApplicationFeignClient jobApplicationFeignClient;

    @Autowired
    private JobSeekerFeignClient jobSeekerFeignClient;

    @Autowired
    private MessageFeignClient messageFeignClient;

    // Save Employer
    public Employer saveEmployer(Employer employer) {

        log.info("Saving employer with email: {}", employer.getEmail());

        Employer savedEmployer = employerRepository.save(employer);

        log.info("Employer saved successfully with ID: {}",
                savedEmployer.getEmployerId());

        return savedEmployer;
    }

    // Get Employer By Id
    public Employer getEmployerById(Long id) {

        log.info("Fetching employer with ID: {}", id);

        return employerRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Employer not found with ID: {}", id);
                    return new EmployerNotFoundException(
                            "Employer not found with id: " + id);
                });
    }

    // Get All Employers
    public List<Employer> getAllEmployers() {

        log.info("Fetching all employers");

        return employerRepository.findAll();
    }

    // Update Employer
    public Employer updateEmployer(Long id, Employer employer) {

        log.info("Updating employer with ID: {}", id);

        Employer existingEmployer = employerRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Employer not found for update. ID: {}", id);
                    return new EmployerNotFoundException(
                            "Employer not found with id: " + id);
                });

        existingEmployer.setOrganizationName(
                employer.getOrganizationName());
        existingEmployer.setEmail(employer.getEmail());
        existingEmployer.setContactNo(employer.getContactNo());
        existingEmployer.setAddress(employer.getAddress());
        existingEmployer.setEmployerName(employer.getEmployerName());
        

        Employer updatedEmployer =
                employerRepository.save(existingEmployer);

        log.info("Employer updated successfully with ID: {}", id);

        return updatedEmployer;
    }

    // Delete Employer
    public void deleteEmployer(Long id) {

        log.info("Deleting employer with ID: {}", id);

        Employer existingEmployer = employerRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Employer not found for deletion. ID: {}", id);
                    return new EmployerNotFoundException(
                            "Employer not found with id: " + id);
                });

        employerRepository.delete(existingEmployer);

        log.info("Employer deleted successfully with ID: {}", id);
    }

    // Post Job
    public JobDto postJob(Long employerId, JobDto jobDto) {

        log.info("Posting job for Employer ID: {}", employerId);

        Employer employer = employerRepository.findById(employerId)
                .orElseThrow(() -> {
                    log.error("Employer not found with ID: {}", employerId);
                    return new EmployerNotFoundException(
                            "Employer not found with id: " + employerId);
                });

        jobDto.setEmployerId(employer.getEmployerId());

        JobDto response = jobFeignClient.createJob(jobDto);

        log.info("Job posted successfully for Employer ID: {}",
                employerId);

        return response;
    }

    // Update Job
    public JobDto updateJob(Long id, JobDto jobDto) {

        log.info("Updating job with ID: {}", id);

        JobDto response = jobFeignClient.updateJob(id, jobDto);

        log.info("Job updated successfully with ID: {}", id);

        return response;
    }

    // Get Jobs By Employer Id
    public List<JobDto> getJobsByEmployerId(Long employerId) {

        log.info("Fetching jobs for Employer ID: {}", employerId);

        return jobFeignClient.getJobsByEmployerId(employerId);
    }

    // Delete Job
    public String deleteJob(Long id) {

        log.info("Deleting job with ID: {}", id);

        jobFeignClient.deleteJob(id);

        log.info("Job deleted successfully with ID: {}", id);

        return "Job deleted successfully";
    }

    // View All Applications
    public List<JobApplicationDto> viewApplications() {

        log.info("Fetching all job applications");

        return jobApplicationFeignClient.viewApplications();
    }

    // View Applications By Job Id
    public List<JobApplicationDto> getApplicationsByJobId(Long jobId) {

        log.info("Fetching applications for Job ID: {}", jobId);

        return jobApplicationFeignClient.getApplicationsByJobId(jobId);
    }

    // Search Job Seekers By Skill Set
    public List<JobSeekerDto> findBySkillSet(String skillSet) {

        log.info("Searching job seekers with skill set: {}", skillSet);

        return jobSeekerFeignClient.findBySkillSet(skillSet);
    }

    // Get Job By Id
    public JobDto getJobById(Long jobId) {

        log.info("Fetching job with ID: {}", jobId);

        return jobFeignClient.getJobById(jobId);
    }

    // Send Message To Job Seeker
    public MessageDto sendMessageToJobSeeker(MessageDto messageDto) {

        log.info("Sending message to job seeker");

        MessageDto response =
                messageFeignClient.sendMessageToJobSeeker(messageDto);

        log.info("Message sent successfully");

        return response;
    }

    // View Messages Sent By Job Seeker
    public List<MessageDto> viewMessagesSentByJobSeeker(Long jobSeekerId) {

        log.info("Fetching messages sent by Job Seeker ID: {}",
                jobSeekerId);

        return messageFeignClient
                .viewMessagesSentByJobSeeker(jobSeekerId);
    }

    // View Messages Received By Job Id
    public List<MessageDto> viewMessagesReceivedByJobId(Long jobId) {

        log.info("Fetching messages received for Job ID: {}", jobId);

        return messageFeignClient.viewMessagesReceivedByJobId(jobId);
    }

    // Get Employer By Email
    public Employer getEmployerByEmail(String email) {

        log.info("Fetching employer with email: {}", email);

        return employerRepository.findByEmail(email);
    }

    // Get Applications By Employer Id
    public List<JobApplicationDto> getApplicationsByEmployerId(
            Long employerId) {

        log.info("Fetching applications for Employer ID: {}",
                employerId);

        return jobApplicationFeignClient
                .getApplicationsByEmployerId(employerId);
    }
}