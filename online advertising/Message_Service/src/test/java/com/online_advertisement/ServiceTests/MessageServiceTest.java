package com.online_advertisement.ServiceTests;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.online_advertisement.DTO.MessageRequest;
import com.online_advertisement.DTO.MessageResponse;
import com.online_advertisement.Entity.Message;
import com.online_advertisement.Exception.MessageNotFoundException;
import com.online_advertisement.Repository.MessageRepository;
import com.online_advertisement.Service.MessageService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class MessageServiceTest {

    @Mock
    private MessageRepository messageRepository;

    @InjectMocks
    private MessageService messageService;

    private MessageRequest createRequest() {
        MessageRequest request = new MessageRequest();
        request.setAdId(1L);
        request.setAdTitle("Mobile Ad");
        request.setProductId(101L);
        request.setProductName("iPhone");
        request.setBuyerId(1L);
        request.setSellerId(2L);
        request.setMessage("Interested in buying");
        request.setChatId(1001L);
        return request;
    }

    private Message createMessage() {
        Message message = new Message();
        message.setMessageId(1L);
        message.setAdId(1L);
        message.setAdTitle("Mobile Ad");
        message.setProductId(101L);
        message.setProductName("iPhone");
        message.setBuyerId(1L);
        message.setSellerId(2L);
        message.setMessage("Interested in buying");
        message.setChatId(1001L);
        message.setSentAt(LocalDateTime.now());
        return message;
    }

    @Test
    void testSendMessageToSeller() {

        MessageRequest request = createRequest();
        Message savedMessage = createMessage();

        when(messageRepository.save(any(Message.class)))
                .thenReturn(savedMessage);

        MessageResponse response =
                messageService.sendMessageToSeller(request);

        assertNotNull(response);
        assertEquals(1L, response.getMessageId());

        verify(messageRepository, times(1))
                .save(any(Message.class));
    }

    @Test
    void testSendMessageToBuyer() {

        MessageRequest request = createRequest();
        Message savedMessage = createMessage();

        when(messageRepository.save(any(Message.class)))
                .thenReturn(savedMessage);

        MessageResponse response =
                messageService.sendMessageToBuyer(request);

        assertNotNull(response);
        assertEquals(1L, response.getMessageId());

        verify(messageRepository).save(any(Message.class));
    }

    @Test
    void testGetAllMessages() {

        when(messageRepository.findAll())
                .thenReturn(List.of(createMessage()));

        List<MessageResponse> responses =
                messageService.getAllMessages();

        assertEquals(1, responses.size());
    }

   

    @Test
    void testGetMessagesByBuyer() {

        when(messageRepository.findByBuyerId(1L))
                .thenReturn(List.of(createMessage()));

        List<MessageResponse> responses =
                messageService.getMessagesByBuyer(1L);

        assertEquals(1, responses.size());
    }

    @Test
    void testGetMessagesBySeller() {

        when(messageRepository.findBySellerId(2L))
                .thenReturn(List.of(createMessage()));

        List<MessageResponse> responses =
                messageService.getMessagesBySeller(2L);

        assertEquals(1, responses.size());
    }

    @Test
    void testEditMessage() {

        Message existing = createMessage();

        MessageRequest request = createRequest();
        request.setMessage("Updated Message");

        existing.setMessage("Updated Message");

        when(messageRepository.findById(1L))
                .thenReturn(Optional.of(existing));

        when(messageRepository.save(any(Message.class)))
                .thenReturn(existing);

        MessageResponse response =
                messageService.editMessage(1L, request);

        assertEquals("Updated Message",
                response.getMessage());
    }

    @Test
    void testEditMessage_NotFound() {

        MessageRequest request = createRequest();

        when(messageRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                MessageNotFoundException.class,
                () -> messageService.editMessage(1L, request));
    }

    @Test
    void testDeleteMessage() {

        Message existing = createMessage();

        when(messageRepository.findById(1L))
                .thenReturn(Optional.of(existing));

        String result =
                messageService.deleteMessage(1L);

        assertEquals(
                "Message deleted successfully",
                result);

        verify(messageRepository)
                .delete(existing);
    }

    @Test
    void testDeleteMessage_NotFound() {

        when(messageRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                MessageNotFoundException.class,
                () -> messageService.deleteMessage(1L));
    }
}