package com.expenseControl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.expenseControl.model")
public class ExpenseControlApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExpenseControlApplication.class, args);
	}

}
