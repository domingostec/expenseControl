package com.expenseControl.controller;

import com.expenseControl.model.ExpenseModel;
import com.expenseControl.service.ExpenseService;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping
    public List<ExpenseModel> list() {
        return expenseService.listAll();
    }

    @PostMapping
    public ExpenseModel create(@RequestBody ExpenseModel expenseModel) {
        return  expenseService.save(expenseModel);
    }

    @GetMapping("/category/{category}")
    public List<ExpenseModel> findByCategory(@PathVariable String category) {
        return expenseService.findByCategory(category);
    }

    @GetMapping("/period")
    public double findByPeriod(@RequestParam String startDate, 
                               @RequestParam String endDate) {
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);                     
        return expenseService.calculateTotal(start, end);
    }    
}

