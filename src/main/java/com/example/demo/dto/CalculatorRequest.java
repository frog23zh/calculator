package com.example.demo.dto;

import jakarta.validation.constraints.*;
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

    @NotNull(message = "Prefix must not be null!")
    @Min(value = 0, message = "Prefix must be >= 0")
    @Max(value = 32, message = "Prefix must be <= 32")
    private Integer prefix;

    @Size(max = 20, message = "Maximum 20 IP addresses allowed!")
    private List<String> ips;

}
