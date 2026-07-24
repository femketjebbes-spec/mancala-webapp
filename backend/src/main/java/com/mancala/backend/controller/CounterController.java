package com.mancala.backend.controller;

import com.mancala.backend.repository.CounterRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/counter")
public class CounterController {
    
    private final CounterRepository counterRepository;

    public CounterController(CounterRepository counterRepository) {
        this.counterRepository = counterRepository;
    }

    @GetMapping
    public ResponseEntity<Integer> getCount() {
        return ResponseEntity.ok(counterRepository.getCount());
    }
    
    @PostMapping("/increment")
    public ResponseEntity<Integer> increment() {
        return ResponseEntity.ok(counterRepository.increment());
    }

    @PostMapping("/decrement")
    public ResponseEntity<Integer> decrement() {
        return ResponseEntity.ok(counterRepository.decrement());
    }
    
} 

