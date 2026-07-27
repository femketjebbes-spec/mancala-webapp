package com.mancala.backend.mapper;

import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mancala.backend.dto.GameStateDto;
import com.mancala.backend.model.Kalaha;
import com.mancala.backend.entity.Game;

@Component
public class GameMapper {
    
    private final ObjectMapper objectMapper = new ObjectMapper();

    public GameStateDto toDto(Kalaha board) {
        int[] boardArray = new int[14];
        for (int i = 0; i < 14; i++) {
            boardArray[i] = board.getNeighbor(i).getContent();
        }
        String player1 = board.getPlayer().getName();
        String player2 = board.getPlayer().getOpponent().getName();
        boolean player1Turn = board.getPlayer().hasTurn();

        return new GameStateDto(boardArray, player1, player2, player1Turn);
    }

    public Game toEntity(Kalaha board) {
        try {
            GameStateDto dto = toDto(board);
            String json = objectMapper.writeValueAsString(dto);
            return new Game(json);
        } catch (Exception e) {
            throw new RuntimeException("Error converting Gameto JSON", e);
        }
    }
}
