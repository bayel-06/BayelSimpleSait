package com.example.BayelSimpleSait.model;

import jakarta.persistence.*;

@Entity
@Table(name="operations")
public class CalculatorModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="firstNum")
    private Integer firstNumber;

    @Column(name="operation")
    private String operation;

    @Column(name="secondNum")
    private Integer secondNum;

    @Column(name="result")
    private Double answer;

    public CalculatorModel( Integer firstNumber, String operation, Integer secondNum, Double answer) {
        this.firstNumber = firstNumber;
        this.operation = operation;
        this.secondNum = secondNum;
        this.answer = answer;
    }

    public Long getId() {
        return id;
    }

    public Integer getFirstNumber() {
        return firstNumber;
    }

    public String getOperation() {
        return operation;
    }

    public Integer getSecondNum() {
        return secondNum;
    }

    public Double getAnswer() {
        return answer;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFirstNumber(Integer firstNumber) {
        this.firstNumber = firstNumber;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public void setSecondNum(Integer secondNum) {
        this.secondNum = secondNum;
    }

    public void setAnswer(Double answer) {
        this.answer = answer;
    }
    public CalculatorModel() {

    }
}
