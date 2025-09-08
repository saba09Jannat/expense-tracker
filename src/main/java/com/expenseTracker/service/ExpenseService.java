package com.expenseTracker.service;

import com.expenseTracker.dto.ExpenseRequest;
import com.expenseTracker.model.Expense;
import com.expenseTracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

  public Expense saveExpense(ExpenseRequest request){
        Expense e =new Expense(request.getAmount(), request.getDescription(),request.getDate(),
         request.getCategory()
        );
        return repository.save(e);
  }
    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }
}
