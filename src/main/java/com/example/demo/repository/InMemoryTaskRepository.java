package com.example.demo.repository;


import com.example.demo.dto.CalculatorResponse;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemoryTaskRepository implements CalculatorRepository {

    private final List<CalculatorResponse> results = new ArrayList<>();

    @Override
    public void save(CalculatorResponse response) {
        results.add(response);
    }

    @Override
    public List<CalculatorResponse> findAll() {
        return new ArrayList<>(results);
    }
}
