package com.mancala.backend.mapper;

import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mancala.backend.dto.GameStateDto;
import com.mancala.backend.model.Kalaha;
import com.mancala.backend.entity.Game;
import com.mancala.backend.model.Bowl;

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

        GameStateDto dto = new GameStateDto(boardArray, player1, player2, player1Turn);
        dto.setWinner(board.getPlayer().whoWon());
        return dto;
    }

    public Game toEntity(Kalaha board) {
        return toEntity(toDto(board));
    } 

    public Game toEntity(GameStateDto dto) {
        try {
            String json = objectMapper.writeValueAsString(dto);
            return new Game(json);
        } catch (Exception e) {
            throw new RuntimeException("Error converting Gameto JSON", e);
        }
    }

    public GameStateDto dtoFromJson(String json) {
        try {
            return objectMapper.readValue(json, GameStateDto.class);
        } catch (Exception e) {
            throw new RuntimeException("Error converting JSON to GameStateDto", e);
        }
    }

    public Kalaha toDomain(Game game){
        GameStateDto dto = dtoFromJson(game.getData());
        Kalaha board = new Bowl(dto.getPlayer1(), dto.getPlayer2());
    
    for (int i = 0; i < 14; i++) {
            board.getNeighbor(i).setContent(dto.getBoard()[i]);
        }
        board.getPlayer().setTurn(dto.isPlayer1Turn());
        board.getPlayer().getOpponent().setTurn(!dto.isPlayer1Turn());
        return board;
    }
}
