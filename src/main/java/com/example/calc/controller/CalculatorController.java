package com.example.calc.controller;

import com.example.calc.service.CalculatorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // RESTful Controller
@RequestMapping("/api/v1/calc") // Temel URL yolu
public class CalculatorController {

    private final CalculatorService calculatorService;

    // Constructor Injection (Bağımlılık Enjeksiyonu)
    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping("/add")
    public double add(@RequestParam double a, @RequestParam double b) {
        return calculatorService.add(a, b);
    }
    
    @GetMapping("/divide")
    public ResponseEntity<?> divide(@RequestParam double a, @RequestParam double b) {
        try {
            double result = calculatorService.divide(a, b);
            return ResponseEntity.ok(result); // HTTP 200 OK
        } catch (IllegalArgumentException e) {
            // Spring Boot bu hatayı yakalayıp 400 Bad Request döndürür
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
}