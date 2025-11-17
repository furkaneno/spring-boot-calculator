package com.example.calc.service;

import org.springframework.stereotype.Service;

@Service // Spring konteynerinde yönetilen bir servis olduğunu belirtir.
public class CalculatorService {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Bölen sıfır olamaz.");
        }
        return a / b;
    }
}