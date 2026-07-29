package com.mancala.backend.mapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import com.mancala.backend.dto.GameStateDto;
import com.mancala.backend.mapper.GameMapper;
import com.mancala.backend.model.Bowl;
import com.mancala.backend.model.Kalaha;
import com.mancala.backend.entity.Game;

import static org.junit.jupiter.api.Assertions.*;


public class GameMapperTest {

    @Test
    public void Maps_new_domain_game_to_dto_game_state() {
        Kalaha board = new Bowl("player1", "player2");
        GameMapper mapper = new GameMapper();
        GameStateDto dto = mapper.toDto(board);

        assertArrayEquals(new int[]{4,4,4,4,4,4,0,4,4,4,4,4,4,0}, dto.getBoard());
        assertEquals("player1", dto.getPlayer1());
        assertEquals("player2", dto.getPlayer2());
        assertEquals(true, dto.isPlayer1Turn());

    }

    @Test
    public void Maps_new_domain_game_to_entity(){
        Kalaha board = new Bowl("player1", "player2");
        GameMapper mapper = new GameMapper();
        Game entity = mapper.toEntity(board);

        assertNotNull(entity);
        assertNotNull(entity.getData());
        assertTrue(entity.getData().contains("\"board\":[4,4,4,4,4,4,0,4,4,4,4,4,4,0]"));
    }
    
    @Test 
    public void Maps_entity_to_dto_game_state() {
        Kalaha board = new Bowl("player1", "player2");
        GameMapper mapper = new GameMapper();
        GameStateDto dto = mapper.toDto(board);

        Game entity = mapper.toEntity(dto);
        GameStateDto dto2 = mapper.dtoFromJson(entity.getData());
        
        assertArrayEquals(dto.getBoard(), dto2.getBoard());
        assertEquals(dto.getPlayer1(), dto2.getPlayer1());
        assertEquals(dto.getPlayer2(), dto2.getPlayer2());
        assertEquals(dto.isPlayer1Turn(), dto2.isPlayer1Turn());
    }

    @Test
    public void Maps_entity_back_to_domain() {
    Kalaha board = new Bowl("player1", "player2");
    GameMapper mapper = new GameMapper();

    Game entity = mapper.toEntity(board);
    Kalaha reconstructed = mapper.toDomain(entity);

    assertArrayEquals(mapper.toDto(board).getBoard(), mapper.toDto(reconstructed).getBoard());
    assertEquals(mapper.toDto(board).getPlayer1(), mapper.toDto(reconstructed).getPlayer1());
    assertEquals(mapper.toDto(board).getPlayer2(), mapper.toDto(reconstructed).getPlayer2());
    assertEquals(mapper.toDto(board).isPlayer1Turn(), mapper.toDto(reconstructed).isPlayer1Turn());
    }
}
