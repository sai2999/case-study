package com.example.Favorite.Service;



import com.example.Favorite.Entity.Favorite;
import com.example.Favorite.Exception.ResourceNotFoundException;
import com.example.Favorite.Feign.JobApplicationFeignClient;
import com.example.Favorite.Repository.FavoriteRepository;
import com.example.Favorite.dto.ApplyJobRequestDTO;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FavoriteServiceTest {

    @Mock
    private FavoriteRepository repository;

    @Mock
    private JobApplicationFeignClient jobApplicationFeignClient;

    @InjectMocks
    private FavoriteService service;

    private Favorite favorite;

    @BeforeEach
    void setUp() {
        favorite = new Favorite();
        favorite.setFavoriteId(1L);
        favorite.setJobId(101L);
        favorite.setJobseekerId(201L);
    }

    @Test
    void testAddFavorite() {

        when(repository.save(any(Favorite.class)))
                .thenReturn(favorite);

        Favorite result = service.addFavorite(favorite);

        assertNotNull(result);
        assertEquals(1L, result.getFavoriteId());

        verify(repository, times(1)).save(favorite);
    }

    @Test
    void testGetAllFavorites() {

        List<Favorite> favorites =
                Arrays.asList(favorite);

        when(repository.findAll())
                .thenReturn(favorites);

        List<Favorite> result =
                service.getAllFavorites();

        assertEquals(1, result.size());

        verify(repository, times(1)).findAll();
    }

    @Test
    void testGetFavoriteById() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(favorite));

        Favorite result =
                service.getFavoriteById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getFavoriteId());
    }

    @Test
    void testGetFavoriteById_NotFound() {

        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> service.getFavoriteById(1L)
        );
    }

   /* @Test
    void testGetFavoritesByJobSeekerId() {

        when(repository.findByJobseekerId(201L))
                .thenReturn(List.of(favorite));

        List<Favorite> result =
                service.getFavoritesByJobSeekerId(201L);

        assertFalse(result.isEmpty());
        assertEquals(201L,
                result.get(0).getJobseekerId());
    }*/

    @Test
    void testRemoveFavorite() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(favorite));

        doNothing().when(repository)
                .delete(favorite);

        service.removeFavorite(1L);

        verify(repository, times(1))
                .delete(favorite);
    }

    @Test
    void testRemoveFavorite_NotFound() {

        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> service.removeFavorite(1L)
        );
    }

    @Test
    void testApplyFromFavorite() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(favorite));

        String response = "Application Submitted";

        when(jobApplicationFeignClient.applyJob(
                any(ApplyJobRequestDTO.class)))
                .thenReturn(response);

        Object result =
                service.applyFromFavorite(1L);

        assertEquals(response, result);

        verify(jobApplicationFeignClient,
                times(1))
                .applyJob(any(ApplyJobRequestDTO.class));
    }

    @Test
    void testApplyFromFavorite_NotFound() {

        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> service.applyFromFavorite(1L)
        );
    }
}