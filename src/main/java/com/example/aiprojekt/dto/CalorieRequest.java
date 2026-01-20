package com.example.aiprojekt.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CalorieRequest {

    @NotNull(message = "Waga jest wymagana")
    @Min(10) @Max(500)
    private Double weight;

    @NotNull(message = "Wzrost jest wymagany")
    @Min(50) @Max(250)
    private Double height;

    @NotNull(message = "Wiek jest wymagany")
    @Min(1) @Max(120)
    private Integer age;

    @NotBlank(message = "Płeć jest wymagana")
    private String gender; // "MALE" lub "FEMALE"

    @NotNull(message = "Poziom aktywności jest wymagany")
    private Double activityLevel; // Współczynnik PAL (np. 1.2, 1.4, 1.6)
}