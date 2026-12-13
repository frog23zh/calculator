package com.example.demo.repository;

import com.example.demo.dto.CalculatorResponse;

import java.util.List;

public interface CalculatorRepository {

    void save(CalculatorResponse response);
    List<CalculatorResponse> findAll();

}
