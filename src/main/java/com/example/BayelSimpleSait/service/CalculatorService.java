package com.example.BayelSimpleSait.service;

import com.example.BayelSimpleSait.model.CalculatorModel;
import com.example.BayelSimpleSait.repository.CalculatorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CalculatorService {
    private final CalculatorRepository calculatorRepository;

    CalculatorService(CalculatorRepository calculatorRepository){
        this.calculatorRepository = calculatorRepository;
    }

    @Transactional
    public CalculatorModel calculateAndSave(Double a, Double b, String op) {
        if (a == null || b == null || op == null) {
            throw new IllegalArgumentException("Заполните все поля");
        }

        double result = switch (op) {
            case "add" -> a + b;
            case "sub" -> a - b;
            case "mul" -> a * b;
            case "div" -> {
                if (b == 0.0) {
                    throw new IllegalArgumentException("На ноль делить нельзя");
                }
                yield a / b;
            }
            default -> throw new IllegalArgumentException("Неизвестная операция: " + op);
        };

        CalculatorModel entity = new CalculatorModel();
        entity.setFirstNumber(a.intValue());
        entity.setOperation(op);
        entity.setSecondNum(b.intValue());
        entity.setAnswer(result);

        return calculatorRepository.save(entity);
    }

}
