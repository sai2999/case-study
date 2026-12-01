package com.example.Message.Repository;

import com.example.Message.Entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    List<Message> findByJobseekerId(Long jobseekerId);

    List<Message> findByEmployerId(Long employerId);

    List<Message> findByJobId(Long jobId);


}