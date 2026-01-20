package com.example.aiprojekt.controller;

import com.example.aiprojekt.dto.BmiRequest;
import com.example.aiprojekt.dto.CalculationResult;
import com.example.aiprojekt.dto.CalorieRequest;
import com.example.aiprojekt.service.CalculatorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class MainController {

    private final CalculatorService calculatorService;

    @GetMapping("/")
    public String dashboard() {
        return "dashboard";
    }

    // --- BMI ---

    @GetMapping("/bmi")
    public String bmiForm(Model model) {
        model.addAttribute("bmiRequest", new BmiRequest());
        return "bmi-calculator";
    }

    @PostMapping("/bmi")
    public String calculateBmi(@Valid BmiRequest bmiRequest, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "bmi-calculator";
        }
        CalculationResult result = calculatorService.calculateBmi(bmiRequest);
        model.addAttribute("result", result);
        return "bmi-calculator";
    }

    // --- KALORIE ---

    @GetMapping("/calories")
    public String calorieForm(Model model) {
        model.addAttribute("calorieRequest", new CalorieRequest());
        return "calorie-calculator";
    }

    @PostMapping("/calories")
    public String calculateCalories(@Valid CalorieRequest calorieRequest, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "calorie-calculator";
        }
        CalculationResult result = calculatorService.calculateCalories(calorieRequest);
        model.addAttribute("result", result);
        return "calorie-calculator";
    }
}