package com.example.Message.Service;

import com.example.Message.Entity.Message;
import com.example.Message.Exception.MessageNotFoundException;
import com.example.Message.Repository.MessageRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService {

    private static final Logger log =
            LoggerFactory.getLogger(MessageService.class);

    private final MessageRepository repository;

    public MessageService(MessageRepository repository) {
        this.repository = repository;
    }

    // Send Message to Shortlisted JobSeeker
    public Message sendMessageToJobSeeker(Message message) {

        log.info("Sending message to JobSeeker ID: {}",
                message.getJobseekerId());

        message.setMessageDate(LocalDateTime.now());

        Message savedMessage = repository.save(message);

        log.info("Message sent successfully. Message ID: {}",
                savedMessage.getMessageId());

        return savedMessage;
    }

    // View All Messages
    public List<Message> getAllMessages() {

        log.info("Fetching all messages");

        List<Message> messages = repository.findAll();

        if (messages.isEmpty()) {

            log.error("No messages found");

            throw new MessageNotFoundException(
                    "No messages found");
        }

        return messages;
    }

    // View Messages Sent By JobSeeker
    public List<Message> viewMessagesSentByJobSeeker(
            Long jobSeekerId) {

        log.info("Fetching messages for JobSeeker ID: {}",
                jobSeekerId);

        List<Message> messages =
                repository.findByJobseekerId(jobSeekerId);

        if (messages.isEmpty()) {

            log.error(
                    "No messages found for JobSeeker ID: {}",
                    jobSeekerId);

            throw new MessageNotFoundException(
                    "No messages found for JobSeeker Id: "
                            + jobSeekerId);
        }

        return messages;
    }

    // View Messages Received By Job Id
    public List<Message> viewMessagesReceivedByJobId(
            Long jobId) {

        log.info("Fetching messages for Job ID: {}",
                jobId);

        List<Message> messages =
                repository.findByJobId(jobId);

        if (messages.isEmpty()) {

            log.error(
                    "No messages found for Job ID: {}",
                    jobId);

            throw new MessageNotFoundException(
                    "No messages found for Job Id: "
                            + jobId);
        }

        return messages;
    }

    // Send Message To Employer Against JobId
    public Message sendMessageToEmployer(
            Message message) {

        log.info("Sending message to Employer ID: {}",
                message.getEmployerId());

        message.setMessageDate(LocalDateTime.now());

        Message savedMessage = repository.save(message);

        log.info("Message sent successfully. Message ID: {}",
                savedMessage.getMessageId());

        return savedMessage;
    }

    // View Messages Received By Employer
    public List<Message> viewMessagesReceivedByEmployer(
            Long employerId) {

        log.info("Fetching messages for Employer ID: {}",
                employerId);

        List<Message> messages =
                repository.findByEmployerId(employerId);

        if (messages.isEmpty()) {

            log.error(
                    "No messages found for Employer ID: {}",
                    employerId);

            throw new MessageNotFoundException(
                    "No messages found for Employer Id: "
                            + employerId);
        }

        return messages;
    }
}