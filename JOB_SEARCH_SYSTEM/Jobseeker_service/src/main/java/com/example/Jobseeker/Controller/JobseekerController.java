package com.example.Jobseeker.Controller;

import com.example.Jobseeker.Entity.Jobseeker;
import com.example.Jobseeker.Service.JobseekerService;
import com.example.Jobseeker.dto.FavoriteDTO;
import com.example.Jobseeker.dto.Jobdto;
import com.example.Jobseeker.dto.MessageDto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobseekers")
public class JobseekerController {

    private static final Logger log =
            LoggerFactory.getLogger(JobseekerController.class);

    private final JobseekerService service;

    public JobseekerController(JobseekerService service) {
        this.service = service;
    }

    // Add Jobseeker
    @PostMapping
    public ResponseEntity<Jobseeker> addJobseeker(
            @RequestBody Jobseeker jobseeker) {

        log.info("Received request to create jobseeker");

        Jobseeker savedJobseeker = service.addJobseeker(jobseeker);

        return new ResponseEntity<>(
                savedJobseeker,
                HttpStatus.CREATED);
    }

    // Get All Jobseekers
    @GetMapping
    public ResponseEntity<List<Jobseeker>> getAllJobseekers() {

        log.info("Received request to fetch all jobseekers");

        return ResponseEntity.ok(
                service.getAllJobseekers());
    }

    // Get Jobseeker By Id
    @GetMapping("/{id}")
    public ResponseEntity<Jobseeker> getJobseekerById(
            @PathVariable Long id) {

        log.info("Received request to fetch jobseeker with ID: {}", id);

        return ResponseEntity.ok(
                service.getJobseekerById(id));
    }

    // Update Jobseeker
    @PutMapping("/{id}")
    public ResponseEntity<Jobseeker> updateJobseeker(
            @PathVariable Long id,
            @RequestBody Jobseeker jobseeker) {

        log.info("Received request to update jobseeker with ID: {}", id);

        return ResponseEntity.ok(
                service.updateJobseeker(id, jobseeker));
    }

    // Delete Jobseeker
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJobseeker(
            @PathVariable Long id) {

        log.info("Received request to delete jobseeker with ID: {}", id);

        return ResponseEntity.ok(
                service.deleteJobseeker(id));
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestParam String email,
            @RequestParam String password) {

        log.info("Received login request for email: {}", email);

        return ResponseEntity.ok(
                service.login(email, password));
    }

    // Search Job by Title
    @GetMapping("/search")
    public List<Jobdto> searchJob(
            @RequestParam String title) {

        log.info("Received request to search jobs by title: {}", title);

        return service.searchJob(title);
    }

    // Search Job by Skills
    @GetMapping("/skills")
    public List<Jobdto> searchBySkills(
            @RequestParam String skills) {

        log.info("Received request to search jobs by skills: {}", skills);

        return service.searchBySkills(skills);
    }

    // Search Job by Company
    @GetMapping("/company")
    public List<Jobdto> searchByCompany(
            @RequestParam String company) {

        log.info("Received request to search jobs by company: {}", company);

        return service.searchByCompany(company);
    }

    // Search Job by Location
    @GetMapping("/location")
    public List<Jobdto> searchByLocation(
            @RequestParam String location) {

        log.info("Received request to search jobs by location: {}", location);

        return service.searchByLocation(location);
    }

    // Get Specific Job Details
    @GetMapping("/jobs/{id}")
    public Jobdto getJobById(
            @PathVariable Long id) {

        log.info("Received request to fetch job with ID: {}", id);

        return service.getJobById(id);
    }

    // Apply For Job
    @PostMapping("/apply")
    public ResponseEntity<String> applyJob(
            @RequestParam Long jobId,
            @RequestParam Long jobSeekerId) {

        log.info("Received request to apply for job. Job ID: {}, JobSeeker ID: {}",
                jobId, jobSeekerId);

        String response =
                service.applyJob(jobId, jobSeekerId);

        return ResponseEntity.ok(response);
    }

    // Add Favorite Job
    @PostMapping("/basket")
    public FavoriteDTO addFavorite(
            @RequestBody FavoriteDTO favorite) {

        log.info("Received request to add favorite job");

        return service.addFavorite(favorite);
    }

    // View Favorites By JobSeeker Id
    @GetMapping("/basket/{jobseekerId}")
    public List<FavoriteDTO> viewFavorites(
            @PathVariable Long jobseekerId) {

        log.info("Received request to fetch favorites for JobSeeker ID: {}",
                jobseekerId);

        return service.viewFavorites(jobseekerId);
    }

    // Get Favorite By Id
    @GetMapping("/basket/favorite/{favoriteId}")
    public FavoriteDTO getFavoriteById(
            @PathVariable Long favoriteId) {

        log.info("Received request to fetch favorite with ID: {}",
                favoriteId);

        return service.getFavoriteById(favoriteId);
    }

    // Remove Favorite
    @DeleteMapping("/basket/{favoriteId}")
    public String removeFavorite(
            @PathVariable Long favoriteId) {

        log.info("Received request to remove favorite with ID: {}",
                favoriteId);

        return service.removeFavorite(favoriteId);
    }

    // Apply Job From Basket
    @PostMapping("/basket/apply/{favoriteId}")
    public ResponseEntity<Object> applyFromBasket(
            @PathVariable Long favoriteId) {

        log.info("Received request to apply job from basket. Favorite ID: {}",
                favoriteId);

        return ResponseEntity.ok(
                service.applyFromBasket(favoriteId));
    }

    // Search Jobseekers By Skill
    @GetMapping("/skill/{skillSet}")
    public List<Jobseeker> findBySkillSet(
            @PathVariable String skillSet) {

        log.info("Received request to search jobseekers by skill: {}",
                skillSet);

        return service.findBySkillSet(skillSet);
    }

    // Send Message To Employer
    @PostMapping("/messages/employer")
    public MessageDto sendMessageToEmployer(
            @RequestBody MessageDto messageDto) {

        log.info("Received request to send message to employer");

        return service.sendMessageToEmployer(messageDto);
    }

    // View Messages Received By Employer
    @GetMapping("/messages/employer/{employerId}")
    public List<MessageDto> viewMessagesReceivedByEmployer(
            @PathVariable Long employerId) {

        log.info("Received request to fetch messages for Employer ID: {}",
                employerId);

        return service.viewMessagesReceivedByEmployer(employerId);
    }

    // Get Jobseeker By Email
    @GetMapping("/email/{email}")
    public Jobseeker getJobseekerByEmail(
            @PathVariable String email) {

        log.info("Received request to fetch jobseeker by email: {}",
                email);

        return service.getJobseekerByEmail(email);
    }
}