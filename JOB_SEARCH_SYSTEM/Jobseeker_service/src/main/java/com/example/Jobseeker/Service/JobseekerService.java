package com.example.Jobseeker.Service;

import com.example.Jobseeker.Entity.Jobseeker;
import com.example.Jobseeker.Exception.JobseekerNotFoundException;
import com.example.Jobseeker.Feign.FavoriteFeignClient;
import com.example.Jobseeker.Feign.JobApplicationFeignClient;
import com.example.Jobseeker.Feign.JobFeignClient;
import com.example.Jobseeker.Feign.MessageFeignClient;
import com.example.Jobseeker.Repository.JobseekerRepository;
import com.example.Jobseeker.dto.ApplyJobRequest;
import com.example.Jobseeker.dto.FavoriteDTO;
import com.example.Jobseeker.dto.Jobdto;
import com.example.Jobseeker.dto.MessageDto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobseekerService {

    private static final Logger log =
            LoggerFactory.getLogger(JobseekerService.class);

    private final JobseekerRepository repository;
    private final JobFeignClient jobFeignClient;

    @Autowired
    private JobApplicationFeignClient jobApplicationFeignClient;

    @Autowired
    private FavoriteFeignClient favoriteFeignClient;

    @Autowired
    private MessageFeignClient messageFeignClient;

    public JobseekerService(JobseekerRepository repository,
                            JobFeignClient jobFeignClient) {
        this.repository = repository;
        this.jobFeignClient = jobFeignClient;
    }

    // Add Jobseeker
    public Jobseeker addJobseeker(Jobseeker jobseeker) {

        log.info("Creating jobseeker with email: {}", jobseeker.getEmail());

        if (repository.findByEmail(jobseeker.getEmail()).isPresent()) {
            log.error("Email already exists: {}", jobseeker.getEmail());
            throw new RuntimeException("Email already exists");
        }

        Jobseeker savedJobseeker = repository.save(jobseeker);

        log.info("Jobseeker created successfully with ID: {}",
                savedJobseeker.getJobseekerId());

        return savedJobseeker;
    }

    // Get All Jobseekers
    public List<Jobseeker> getAllJobseekers() {

        log.info("Fetching all jobseekers");

        return repository.findAll();
    }

    // Get Jobseeker By Id
    public Jobseeker getJobseekerById(Long id) {

        log.info("Fetching jobseeker with ID: {}", id);

        return repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Jobseeker not found with ID: {}", id);

                    return new JobseekerNotFoundException(
                            "Jobseeker not found with id: " + id);
                });
    }

    // Update Jobseeker
    public Jobseeker updateJobseeker(Long id, Jobseeker jobseeker) {

        log.info("Updating jobseeker with ID: {}", id);

        Jobseeker existingJobseeker = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Jobseeker not found with ID: {}", id);

                    return new JobseekerNotFoundException(
                            "Jobseeker not found with id: " + id);
                });

        existingJobseeker.setJobseekerName(
                jobseeker.getJobseekerName());
        existingJobseeker.setEmail(jobseeker.getEmail());
        existingJobseeker.setPassword(jobseeker.getPassword());
        existingJobseeker.setContactNo(jobseeker.getContactNo());
        existingJobseeker.setSkillSet(jobseeker.getSkillSet());
        existingJobseeker.setAddress(jobseeker.getAddress());

        Jobseeker updatedJobseeker =
                repository.save(existingJobseeker);

        log.info("Jobseeker updated successfully with ID: {}", id);

        return updatedJobseeker;
    }

    // Delete Jobseeker
    public String deleteJobseeker(Long id) {

        log.info("Deleting jobseeker with ID: {}", id);

        Jobseeker existingJobseeker = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Jobseeker not found with ID: {}", id);

                    return new JobseekerNotFoundException(
                            "Jobseeker not found with id: " + id);
                });

        repository.delete(existingJobseeker);

        log.info("Jobseeker deleted successfully with ID: {}", id);

        return "Jobseeker deleted successfully";
    }

    // Login
    public String login(String email, String password) {

        log.info("Login attempt for email: {}", email);

        Jobseeker jobseeker = repository.findByEmail(email)
                .orElseThrow(() -> {
                    log.error("Invalid email: {}", email);

                    return new JobseekerNotFoundException(
                            "Invalid Email");
                });

        if (!jobseeker.getPassword().equals(password)) {

            log.error("Invalid password for email: {}", email);

            throw new RuntimeException("Invalid Password");
        }

        log.info("Login successful for email: {}", email);

        return "Login Successful";
    }

    // Search by Job Title
    public List<Jobdto> searchJob(String title) {

        log.info("Searching jobs by title: {}", title);

        return jobFeignClient.searchJob(title);
    }

    // Search by Skills
    public List<Jobdto> searchBySkills(String skills) {

        log.info("Searching jobs by skills: {}", skills);

        return jobFeignClient.searchBySkills(skills);
    }

    // Search by Company
    public List<Jobdto> searchByCompany(String company) {

        log.info("Searching jobs by company: {}", company);

        return jobFeignClient.searchByCompany(company);
    }

    // Search by Location
    public List<Jobdto> searchByLocation(String location) {

        log.info("Searching jobs by location: {}", location);

        return jobFeignClient.searchByLocation(location);
    }

    // Get Job By Id
    public Jobdto getJobById(Long id) {

        log.info("Fetching job with ID: {}", id);

        return jobFeignClient.getJobById(id);
    }

    // Apply Job
    public String applyJob(Long jobId, Long jobSeekerId) {

        log.info("Applying for Job ID: {} by JobSeeker ID: {}",
                jobId, jobSeekerId);

        ApplyJobRequest request = new ApplyJobRequest();

        request.setJobId(jobId);
        request.setJobSeekerId(jobSeekerId);

        String response =
                jobApplicationFeignClient.applyJob(request);

        log.info("Job application submitted successfully");

        return response;
    }

    // Add Favorite
    public FavoriteDTO addFavorite(FavoriteDTO favorite) {

        log.info("Adding favorite job");

        return favoriteFeignClient.addFavorite(favorite);
    }

    // View Favorites
    public List<FavoriteDTO> viewFavorites(Long jobseekerId) {

        log.info("Fetching favorites for JobSeeker ID: {}",
                jobseekerId);

        return favoriteFeignClient
                .getFavoritesByJobSeekerId(jobseekerId);
    }

    // Get Favorite By Id
    public FavoriteDTO getFavoriteById(Long favoriteId) {

        log.info("Fetching favorite with ID: {}", favoriteId);

        return favoriteFeignClient.getFavoriteById(favoriteId);
    }

    // Remove Favorite
    public String removeFavorite(Long favoriteId) {

        log.info("Removing favorite with ID: {}", favoriteId);

        return favoriteFeignClient.removeFavorite(favoriteId);
    }

    // Apply From Basket
    public Object applyFromBasket(Long favoriteId) {

        log.info("Applying from basket. Favorite ID: {}",
                favoriteId);

        return favoriteFeignClient
                .applyFromFavorite(favoriteId);
    }

    // Search Jobseekers By Skill
    public List<Jobseeker> findBySkillSet(String skillSet) {

        log.info("Searching jobseekers with skill: {}",
                skillSet);

        return repository
                .findBySkillSetContainingIgnoreCase(skillSet);
    }

    // Send Message To Employer
    public MessageDto sendMessageToEmployer(
            MessageDto messageDto) {

        log.info("Sending message to employer");

        MessageDto response =
                messageFeignClient
                        .sendMessageToEmployer(messageDto);

        log.info("Message sent successfully");

        return response;
    }

    // View Messages Received By Employer
    public List<MessageDto> viewMessagesReceivedByEmployer(
            Long employerId) {

        log.info("Fetching messages for Employer ID: {}",
                employerId);

        return messageFeignClient
                .viewMessagesReceivedByEmployer(employerId);
    }

    // Get Jobseeker By Email
    public Jobseeker getJobseekerByEmail(String email) {

        log.info("Fetching jobseeker with email: {}", email);

        return repository.findByEmail(email)
                .orElseThrow(() -> {
                    log.error("Jobseeker not found with email: {}",
                            email);

                    return new JobseekerNotFoundException(
                            "Jobseeker not found with email: "
                                    + email);
                });
    }
}