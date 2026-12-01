package com.example.Favorite.Repository;



import com.example.Favorite.Entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Long> {

    List<Favorite> findByJobseekerId(Long jobseekerId);

    
    
    Optional<Favorite> findByJobIdAndJobseekerId(
            Long jobId,
            Long jobseekerId);
    
    
    
}



