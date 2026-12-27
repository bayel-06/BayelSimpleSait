package com.example.BayelSimpleSait.repository;

import com.example.BayelSimpleSait.model.CalculatorModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CalculatorRepository extends JpaRepository<CalculatorModel,Long> {
}
