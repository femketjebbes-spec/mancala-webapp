package com.mancala.backend.repository;

import org.springframework.stereotype.Repository;

@Repository 
public class CounterRepository {
    private int counter = 0;

    public int getCount() {
        return counter;
    }

    public int increment() {
        counter++;
        return counter;
    }

    public int decrement() {
        counter--;
        return counter;
    }
}
