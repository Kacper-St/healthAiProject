package com.example.aiprojekt.service;

import com.example.aiprojekt.dto.BmiRequest;
import com.example.aiprojekt.dto.CalculationResult;
import com.example.aiprojekt.dto.CalorieRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class CalculatorService {

    private final ModelMapper modelMapper;

    public CalculationResult calculateBmi(BmiRequest request) {
        double heightInMeters = request.getHeight() / 100;
        double bmiValue = round(request.getWeight() / (heightInMeters * heightInMeters));

        // Użycie ModelMapper do stworzenia bazowego obiektu wyniku
        CalculationResult result = modelMapper.map(request, CalculationResult.class);

        // Ręczne ustawienie pól specyficznych dla wyniku
        result.setValue(bmiValue);
        result.setInterpretation(interpretBmi(bmiValue));

        return result;
    }

    public CalculationResult calculateCalories(CalorieRequest request) {
        double bmr;
        if ("MALE".equalsIgnoreCase(request.getGender())) {
            bmr = (10 * request.getWeight()) + (6.25 * request.getHeight()) - (5 * request.getAge()) + 5;
        } else {
            bmr = (10 * request.getWeight()) + (6.25 * request.getHeight()) - (5 * request.getAge()) - 161;
        }

        double totalCalories = round(bmr * request.getActivityLevel());

        CalculationResult result = modelMapper.map(request, CalculationResult.class);
        result.setValue(totalCalories);
        result.setInterpretation("Twoje dzienne zapotrzebowanie (TDEE)");

        return result;
    }

    private String interpretBmi(double bmi) {
        if (bmi < 18.5) return "Niedowaga";
        if (bmi < 25) return "Waga prawidłowa";
        if (bmi < 30) return "Nadwaga";
        return "Otyłość";
    }

    private double round(double value) {
        return BigDecimal.valueOf(value)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }
}