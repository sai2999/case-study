package com.example.Jobservice.Repository;

import com.example.Jobservice.Entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByJobTitleContainingIgnoreCase(String jobTitle);
    

    List<Job> findBySkillsContainingIgnoreCase(String skills);

       List<Job> findByCompanyContainingIgnoreCase(String company);

       List<Job> findByLocationContainingIgnoreCase(String location);
       

       List<Job> findByEmployerId(Long employerId);


}