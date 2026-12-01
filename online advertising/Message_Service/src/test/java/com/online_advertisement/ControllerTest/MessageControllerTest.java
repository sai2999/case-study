package com.online_advertisement.ControllerTest;


import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.online_advertisement.Controller.MessageController;
import com.online_advertisement.DTO.MessageRequest;
import com.online_advertisement.DTO.MessageResponse;
import com.online_advertisement.Service.MessageService;
import org.mockito.Mock;


@WebMvcTest(MessageController.class)
class MessageControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MessageService messageService;

    @Autowired
    private ObjectMapper objectMapper;

    private MessageRequest createRequest() {
        MessageRequest request = new MessageRequest();
        request.setAdId(1L);
        request.setAdTitle("Test Ad");
        request.setProductId(101L);
        request.setProductName("Laptop");
        request.setBuyerId(1L);
        request.setSellerId(2L);
        request.setMessage("Test Message");
        request.setChatId(1001L);
        return request;
    }

    @Test
    void testSendMessageToSeller() throws Exception {

        MessageRequest request = createRequest();
        MessageResponse response = new MessageResponse();

        Mockito.when(messageService.sendMessageToSeller(any(MessageRequest.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/messages/send-to-seller")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value(201));
    }

    @Test
    void testSendMessageToBuyer() throws Exception {

        MessageRequest request = createRequest();
        MessageResponse response = new MessageResponse();

        Mockito.when(messageService.sendMessageToBuyer(any(MessageRequest.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/messages/send-to-buyer")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value(201));
    }

    @Test
    void testGetAllMessages() throws Exception {

        Mockito.when(messageService.getAllMessages())
                .thenReturn(List.of(new MessageResponse()));

        mockMvc.perform(get("/api/messages"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200));
    }


    @Test
    void testGetMessagesByBuyer() throws Exception {

        Mockito.when(messageService.getMessagesByBuyer(1L))
                .thenReturn(List.of(new MessageResponse()));

        mockMvc.perform(get("/api/messages/buyer/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200));
    }

    @Test
    void testGetMessagesBySeller() throws Exception {

        Mockito.when(messageService.getMessagesBySeller(1L))
                .thenReturn(List.of(new MessageResponse()));

        mockMvc.perform(get("/api/messages/seller/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200));
    }

    @Test
    void testEditMessage() throws Exception {

        MessageRequest request = createRequest();
        MessageResponse response = new MessageResponse();

        Mockito.when(messageService.editMessage(
                Mockito.eq(1L),
                any(MessageRequest.class)))
                .thenReturn(response);

        mockMvc.perform(put("/api/messages/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andDo(org.springframework.test.web.servlet.result.MockMvcResultHandlers.print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200));
    }

    @Test
    void testDeleteMessage() throws Exception {

        Mockito.when(messageService.deleteMessage(1L))
                .thenReturn("Message Deleted");

        mockMvc.perform(delete("/api/messages/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200));
    }

}