package com.example.Message.Controller;

import com.example.Message.Entity.Message;
import com.example.Message.Service.MessageService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class MessageControllerTest {

    private MockMvc mockMvc;
    private MessageService messageService;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        messageService = Mockito.mock(MessageService.class);
        MessageController controller = new MessageController(messageService);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();

        objectMapper = new ObjectMapper();
    }

    @Test
    void testSendMessageToJobSeeker() throws Exception {

        Message message = new Message();
        message.setMessageId(1L);

        when(messageService.sendMessageToJobSeeker(any(Message.class)))
                .thenReturn(message);

        mockMvc.perform(post("/messages/jobseeker")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(message)))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAllMessages() throws Exception {

        Message message = new Message();
        message.setMessageId(1L);

        List<Message> messages = Arrays.asList(message);

        when(messageService.getAllMessages())
                .thenReturn(messages);

        mockMvc.perform(get("/messages"))
                .andExpect(status().isOk());
    }

    @Test
    void testViewMessagesSentByJobSeeker() throws Exception {

        Message message = new Message();
        message.setMessageId(1L);

        when(messageService.viewMessagesSentByJobSeeker(1L))
                .thenReturn(List.of(message));

        mockMvc.perform(get("/messages/jobseeker/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testViewMessagesReceivedByJobId() throws Exception {

        Message message = new Message();
        message.setMessageId(1L);

        when(messageService.viewMessagesReceivedByJobId(1L))
                .thenReturn(List.of(message));

        mockMvc.perform(get("/messages/job/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testSendMessageToEmployer() throws Exception {

        Message message = new Message();
        message.setMessageId(1L);

        when(messageService.sendMessageToEmployer(any(Message.class)))
                .thenReturn(message);

        mockMvc.perform(post("/messages/employer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(message)))
                .andExpect(status().isOk());
    }

    @Test
    void testViewMessagesReceivedByEmployer() throws Exception {

        Message message = new Message();
        message.setMessageId(1L);

        when(messageService.viewMessagesReceivedByEmployer(1L))
                .thenReturn(List.of(message));

        mockMvc.perform(get("/messages/employer/1"))
                .andExpect(status().isOk());
    }
}