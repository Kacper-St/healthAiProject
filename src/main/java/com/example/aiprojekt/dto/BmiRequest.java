package com.example.aiprojekt.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BmiRequest {

    @NotNull(message = "Waga jest wymagana")
    @Min(value = 10, message = "Waga musi być większa niż 10kg")
    @Max(value = 500, message = "Waga nie może przekraczać 500kg")
    private Double weight;

    @NotNull(message = "Wzrost jest wymagany")
    @Min(value = 50, message = "Wzrost musi być większy niż 50cm")
    @Max(value = 250, message = "Wzrost nie może przekraczać 250cm")
    private Double height; // podawany w cm
}