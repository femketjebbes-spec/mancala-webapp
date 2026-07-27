package com.mancala.backend.dto;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.*;

public class GameStateTest {
    
    @Test
    public void A_game_state_holds_the_given_board_players_and_turn() {
    int[] board = new int[]{4,4,4,4,4,4,0,4,4,4,4,4,4,0};
    var gameState = new GameStateDto(board, "player1", "player2", true);

    assertArrayEquals(board, gameState.getBoard());
    assertEquals("player1", gameState.getPlayer1());
    assertEquals("player2", gameState.getPlayer2());
    assertEquals(true, gameState.isPlayer1Turn());
    }
    
}
