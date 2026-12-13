package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CalculatorResponse {

    private String ip;
    private String mask;
    private String network;
    private String broadcast;
    private String firstHost;
    private String lastHost;

}
