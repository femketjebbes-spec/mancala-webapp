package com.mancala.backend.controller;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import com.mancala.backend.dto.GameStateDto;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class GameControllerIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");


    @Autowired
    private TestRestTemplate restTemplate;

   @Test
   public void Post_creates_and_persists_a_game(){
    
        ResponseEntity<GameStateDto> response = restTemplate.postForEntity("/api/games", null, GameStateDto.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertArrayEquals(new int[]{4,4,4,4,4,4,0,4,4,4,4,4,4,0}, response.getBody().getBoard());
      
    }

    @Test
    public void Playing_a_move_updates_the_board(){
        ResponseEntity<GameStateDto> createResponse = restTemplate.postForEntity("/api/games", null, GameStateDto.class);
        Long gameId = createResponse.getBody().getId();

        ResponseEntity<GameStateDto> moveResponse = restTemplate.postForEntity("/api/games/" + gameId + "/moves/0", null, GameStateDto.class);

        assertEquals(HttpStatus.OK, moveResponse.getStatusCode());
        int[] board = moveResponse.getBody().getBoard();
        assertEquals(0, board[0]);
        assertEquals(5, board[1]);
    }
   }

