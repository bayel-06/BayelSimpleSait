package com.example.BayelSimpleSait.controller;

import com.example.BayelSimpleSait.model.CalculatorModel;
import com.example.BayelSimpleSait.service.CalculatorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/calculator")
@CrossOrigin(origins = "*")
public class CalculatorApiController {

    private final CalculatorService calculatorService;

    public CalculatorApiController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @PostMapping
    public ResponseEntity<?> calculate(@RequestParam Double a,
                                       @RequestParam Double b,
                                       @RequestParam String op) {
        try {
            CalculatorModel saved = calculatorService.calculateAndSave(a, b, op);
            return ResponseEntity.ok(Map.of(
                    "id", saved.getId(),
                    "result", saved.getAnswer()
            ));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", ex.getMessage()
            ));
        }
    }
}