package com.example.Message.Service;



import com.example.Message.Entity.Message;
import com.example.Message.Exception.MessageNotFoundException;
import com.example.Message.Repository.MessageRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MessageServiceTest {

    @Mock
    private MessageRepository repository;

    @InjectMocks
    private MessageService service;

    private Message message;

    @BeforeEach
    void setUp() {
        message = new Message();
        message.setMessageId(1L);
        message.setDescription("Test Message");
        message.setJobseekerId(100L);
        message.setEmployerId(200L);
        message.setJobId(300L);
    }

    @Test
    void testSendMessageToJobSeeker() {

        when(repository.save(any(Message.class)))
                .thenReturn(message);

        Message result = service.sendMessageToJobSeeker(message);

        assertNotNull(result);
        verify(repository, times(1)).save(message);
        assertNotNull(message.getMessageDate());
    }

    @Test
    void testGetAllMessages() {

        when(repository.findAll())
                .thenReturn(List.of(message));

        List<Message> result = service.getAllMessages();

        assertEquals(1, result.size());
        verify(repository).findAll();
    }

    @Test
    void testGetAllMessagesThrowsException() {

        when(repository.findAll())
                .thenReturn(Collections.emptyList());

        assertThrows(
                MessageNotFoundException.class,
                () -> service.getAllMessages()
        );
    }

    @Test
    void testViewMessagesSentByJobSeeker() {

        when(repository.findByJobseekerId(100L))
                .thenReturn(List.of(message));

        List<Message> result =
                service.viewMessagesSentByJobSeeker(100L);

        assertEquals(1, result.size());
        verify(repository).findByJobseekerId(100L);
    }

    @Test
    void testViewMessagesSentByJobSeekerThrowsException() {

        when(repository.findByJobseekerId(100L))
                .thenReturn(Collections.emptyList());

        assertThrows(
                MessageNotFoundException.class,
                () -> service.viewMessagesSentByJobSeeker(100L)
        );
    }

    @Test
    void testViewMessagesReceivedByJobId() {

        when(repository.findByJobId(300L))
                .thenReturn(List.of(message));

        List<Message> result =
                service.viewMessagesReceivedByJobId(300L);

        assertEquals(1, result.size());
        verify(repository).findByJobId(300L);
    }

    @Test
    void testViewMessagesReceivedByJobIdThrowsException() {

        when(repository.findByJobId(300L))
                .thenReturn(Collections.emptyList());

        assertThrows(
                MessageNotFoundException.class,
                () -> service.viewMessagesReceivedByJobId(300L)
        );
    }

    @Test
    void testSendMessageToEmployer() {

        when(repository.save(any(Message.class)))
                .thenReturn(message);

        Message result =
                service.sendMessageToEmployer(message);

        assertNotNull(result);
        assertNotNull(message.getMessageDate());
        verify(repository).save(message);
    }

    @Test
    void testViewMessagesReceivedByEmployer() {

        when(repository.findByEmployerId(200L))
                .thenReturn(List.of(message));

        List<Message> result =
                service.viewMessagesReceivedByEmployer(200L);

        assertEquals(1, result.size());
        verify(repository).findByEmployerId(200L);
    }

    @Test
    void testViewMessagesReceivedByEmployerThrowsException() {

        when(repository.findByEmployerId(200L))
                .thenReturn(Collections.emptyList());

        assertThrows(
                MessageNotFoundException.class,
                () -> service.viewMessagesReceivedByEmployer(200L)
        );
    }
}