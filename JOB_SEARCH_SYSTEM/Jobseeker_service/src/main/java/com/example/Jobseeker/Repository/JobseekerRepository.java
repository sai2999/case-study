package com.example.Jobseeker.Repository;

import com.example.Jobseeker.Entity.Jobseeker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JobseekerRepository extends JpaRepository<Jobseeker, Long> {

    // For login
    Optional<Jobseeker> findByEmail(String email);

    // Check email exists during registration
    boolean existsByEmail(String email);
    

    List<Jobseeker> findBySkillSetContainingIgnoreCase(
            String skillSet);


}

