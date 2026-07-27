package com.mancala.backend.entity;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.*;

public class GameTest {
    @Test
    public void Game_entity_holds_id_and_json_state(){
        var game = new Game();
        game.setId(1L);
        game.setData("{\"board\":[4,4,4,4,4,4,0,4,4,4,4,4,4,0]}");
        
        assertEquals(1L, game.getId());
        assertEquals("{\"board\":[4,4,4,4,4,4,0,4,4,4,4,4,4,0]}", game.getData());
    }
}
