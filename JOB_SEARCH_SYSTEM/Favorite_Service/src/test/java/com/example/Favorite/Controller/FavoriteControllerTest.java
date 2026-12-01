package com.example.Favorite.Controller;



import com.example.Favorite.Entity.Favorite;
import com.example.Favorite.Service.FavoriteService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FavoriteController.class)
class FavoriteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FavoriteService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddFavorite() throws Exception {

        Favorite favorite = new Favorite();
        favorite.setFavoriteId(1L);
        favorite.setJobseekerId(101L);
        favorite.setJobId(201L);

        Mockito.when(service.addFavorite(any(Favorite.class)))
                .thenReturn(favorite);

        mockMvc.perform(post("/favorites")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(favorite)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.favoriteId").value(1));
    }

    @Test
    void testGetAllFavorites() throws Exception {

        Favorite favorite = new Favorite();
        favorite.setFavoriteId(1L);

        List<Favorite> favorites =
                Arrays.asList(favorite);

        Mockito.when(service.getAllFavorites())
                .thenReturn(favorites);

        mockMvc.perform(get("/favorites"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void testGetFavoriteById() throws Exception {

        Favorite favorite = new Favorite();
        favorite.setFavoriteId(1L);

        Mockito.when(service.getFavoriteById(1L))
                .thenReturn(favorite);

        mockMvc.perform(get("/favorites/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.favoriteId").value(1));
    }

    /*@Test
    void testGetFavoritesByJobSeekerId() throws Exception {

        Favorite favorite = new Favorite();
        favorite.setFavoriteId(1L);
        favorite.setJobseekerId(101L);

        Mockito.when(
                service.getFavoritesByJobSeekerId(101L))
                .thenReturn(List.of(favorite));

        mockMvc.perform(
                        get("/favorites/jobseeker/101"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].jobseekerId")
                        .value(101));
    }*/

    @Test
    void testRemoveFavorite() throws Exception {

        Mockito.doNothing()
                .when(service)
                .removeFavorite(1L);

        mockMvc.perform(delete("/favorites/1"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "Favorite removed successfully"));
    }

    @Test
    void testApplyFromFavorite() throws Exception {

        String response = "Application Submitted";

        Mockito.when(
                service.applyFromFavorite(anyLong()))
                .thenReturn(response);

        mockMvc.perform(
                        post("/favorites/apply/1"))
                .andExpect(status().isOk())
                .andExpect(content().string(response));
    }
}