package com.mancala.backend.dto;

public class GameStateDto {

    private int[] board;
    private String player1;
    private String player2;
    private boolean player1Turn;
    private Long id;
    private String winner;

    public GameStateDto() {
    }

    public GameStateDto(int[] board, String player1, String player2, boolean player1Turn) {
        this.board = board;
        this.player1 = player1;
        this.player2 = player2;
        this.player1Turn = player1Turn;
    }

    public int[] getBoard() {
        return board;
    }

    public void setBoard(int[] board) {
        this.board = board;
    }

    public String getPlayer1() {
        return player1;
    }

    public void setPlayer1(String player1) {
        this.player1 = player1;
    }

    public String getPlayer2() {
        return player2;
    }

    public void setPlayer2(String player2) {
        this.player2 = player2;
    }

    public boolean isPlayer1Turn() {
        return player1Turn;
    }

    public void setPlayer1Turn(boolean player1Turn) {
        this.player1Turn = player1Turn;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWinner() {
        return winner;
    }

    public void setWinner(String winner) {
        this.winner = winner;
    }
}
