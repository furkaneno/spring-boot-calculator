package com.example.calc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest { 

    private CalculatorService calculatorService;

    @BeforeEach // Her testten önce çalıştırılacak kurulum metodu
    void setUp() {
        calculatorService = new CalculatorService();
    }

    @Test
    void testAdd() {
        assertEquals(5.0, calculatorService.add(2.0, 3.0), "Toplama doğru çalışmalı.");
    }

    @Test
    void testDivideByZero() {
        // Sıfıra bölme durumunda hata fırlatıldığını kontrol et
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculatorService.divide(6.0, 0.0);
        });

        assertTrue(exception.getMessage().contains("Bölen sıfır olamaz."));
    }
    // Diğer test metotları (subtract, multiply) aynı şekilde eklenebilir.
}