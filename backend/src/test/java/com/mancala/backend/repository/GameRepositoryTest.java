package com.mancala.backend.repository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import com.mancala.backend.entity.Game;


import static org.junit.jupiter.api.Assertions.*;

    
    @DataJpaTest
    public class GameRepositoryTest {
        @Autowired
        private GameRepository repository;

        @Test
        public void can_save_and_retrieve_game() {
            Game game = new Game("{\"board\":[4,4,4,4,4,4,0,4,4,4,4,4,4,0],\"player1\":\"player1\",\"player2\":\"player2\",\"player1Turn\":true}");
            Game saved = repository.save(game);

            Game foundGame = repository.findById(game.getId()).orElse(null);
            

            assertEquals(saved.getData(), foundGame.getData());
            assertEquals(saved.getId(), foundGame.getId());
        }
    }

