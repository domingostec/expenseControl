package com.expenseControl.repository;

import com.expenseControl.model.ExpenseModel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
 import java.util.List;


public interface ExpenseRepository extends JpaRepository<ExpenseModel, Long> {

    List<ExpenseModel> findByCategory(String category);

    List<ExpenseModel> findByDateBetween(LocalDate startDate, LocalDate endDate);

}
