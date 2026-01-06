package com.expenseControl.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class ExpenseModel{

    
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private  String expense;
    private double amount;
    private String category;
    private LocalDate date;

    public ExpenseModel(){}


    public ExpenseModel(String expense, double amount, String category, LocalDate date) {
        this.expense = expense;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public Long getId() {return id;}

    public String getExpense() {return expense;}

    public double getAmount() {return amount;}

    public String getCategory() {return category;}

    public LocalDate getDate() {return date;}

    public void setExpense(String expense) { this.expense = expense; }

    public void setAmount(double amount) { this.amount = amount; }

    public void setCategory(String category) { this.category = category; }

    public void setDate(LocalDate date) { this.date = date; }



}
