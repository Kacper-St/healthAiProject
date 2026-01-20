package com.example.aiprojekt.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CalculationResult {
    private Double value;
    private String interpretation; // Np. "Nadwaga", "Prawidłowa masa ciała"
}