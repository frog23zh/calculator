package com.example.demo.controller;

import com.example.demo.dto.CalculatorRequest;
import com.example.demo.dto.CalculatorResponse;
import com.example.demo.service.CalculatorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/calculator")
@RequiredArgsConstructor
public class CalculatorController {

    private final CalculatorService service;

    @PostMapping("/calculate")
    public CalculatorResponse calculate(
            @Valid @RequestBody CalculatorRequest request) {

        return service.calculate(
                request.getIp(),
                request.getPrefix()
        );
    }

    @PostMapping("/find")
    public List<String> find(
            @Valid @RequestBody CalculatorRequest request) {

        return service.findSameSubnet(
                request.getIp(),
                request.getPrefix(),
                request.getIps()
        );
    }

    @GetMapping("/all")
    public List<CalculatorResponse> findAll() {
        return service.findAll();
    }
}
