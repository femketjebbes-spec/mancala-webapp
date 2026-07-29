package com.mancala.backend.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mancala.backend.mapper.GameMapper;
import com.mancala.backend.model.Bowl;
import com.mancala.backend.repository.GameRepository;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.mancala.backend.dto.GameStateDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.mancala.backend.model.Kalaha;
import com.mancala.backend.entity.Game;


@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GameMapper mapper;
    private final GameRepository repository;

    public GameController(GameMapper mapper, GameRepository repository) {
        this.mapper = mapper;
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<GameStateDto> createGame(){
        Kalaha board = new Bowl("player1", "player2");
        GameStateDto dto = mapper.toDto(board);

        Game entity = mapper.toEntity(dto);
        Game saved  = repository.save(entity);

        dto.setId(saved.getId());
        return new ResponseEntity<>(dto,HttpStatus.CREATED);
    }

    @PostMapping("/{id}/moves/{pitIndex}")
    public ResponseEntity<GameStateDto> playMove(@PathVariable Long id, @PathVariable int pitIndex) {
    Game entity = repository.findById(id).orElseThrow();
    Kalaha board = mapper.toDomain(entity);

    Kalaha selected = board.getNeighbor(pitIndex);
    if (selected instanceof Bowl bowl) {
        bowl.play();
    }

    GameStateDto dto = mapper.toDto(board);
    dto.setId(id);

    Game updated = mapper.toEntity(dto);
    updated.setId(id);
    repository.save(updated);

    return new ResponseEntity<>(dto, HttpStatus.OK);
    
    }
    
}