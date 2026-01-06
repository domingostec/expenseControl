package com.expenseControl.service;

import com.expenseControl.model.ExpenseModel;
import com.expenseControl.repository.ExpenseRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.time.LocalDate;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public List<ExpenseModel> listAll(){
        return expenseRepository.findAll();
    }

    public ExpenseModel save(ExpenseModel expenseModel){
        return expenseRepository.save(expenseModel);
    }

    public List<ExpenseModel> findByCategory(String category){
        return expenseRepository.findByCategory(category);
    }

    public double calculateTotal(LocalDate startDate, LocalDate endDate){
        return expenseRepository.findByDateBetween(startDate, endDate) 
        .stream()
        .mapToDouble(ExpenseModel::getAmount)
        .sum();
    }

}
