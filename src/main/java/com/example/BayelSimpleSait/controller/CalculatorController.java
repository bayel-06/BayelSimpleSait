package com.example.BayelSimpleSait.controller;

import com.example.BayelSimpleSait.model.CalculatorModel;
import com.example.BayelSimpleSait.service.CalculatorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {
    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }
    @GetMapping("/count")
    public String count(){
        return "calculator";
    }

    @PostMapping("/calculator")
    public String calculate(@RequestParam Double a,
                            @RequestParam Double b,
                            @RequestParam String op,
                            Model model) {
        model.addAttribute("a", a);
        model.addAttribute("b", b);
        model.addAttribute("op", op);

        try {
            CalculatorModel saved = calculatorService.calculateAndSave(a, b, op);
            model.addAttribute("result", saved.getAnswer());
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
        }

        return "calculator";
    }
}
