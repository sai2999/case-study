package com.example.JobApplication.Repository;



import com.example.JobApplication.Entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByJobId(Long jobId);

    List<JobApplication> findByJobSeekerId(Long jobSeekerId);
    
    List<JobApplication> findByEmployerId(Long employerId);
    
    boolean existsByJobIdAndJobSeekerId(Long jobId,Long jobSeekerId);
    	
    		
    
}
