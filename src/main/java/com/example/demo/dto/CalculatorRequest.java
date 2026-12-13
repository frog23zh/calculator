package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CalculatorRequest {

    @NotBlank(message="IP must not be blank!")
    private String ip;

    @NotBlank(message="Prefix must not be blank!")
    private Integer prefix;

    @Size(max=20, message="Maximum 20 IP addresses allowed!")
    private List<String> ips;

}
