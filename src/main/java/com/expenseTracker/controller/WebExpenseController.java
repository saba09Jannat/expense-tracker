package com.expenseTracker.controller;

import com.expenseTracker.dto.ExpenseRequest;
import com.expenseTracker.model.Expense;
import com.expenseTracker.model.ExpenseCategory;
import com.expenseTracker.service.ExpenseService;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import java.util.List;

@Controller
public class WebExpenseController {

private final ExpenseService service;

    public WebExpenseController(ExpenseService service) {
        this.service = service;
    }


    // Save expense
    @PostMapping("/expenses/add")
    public String saveExpense(@ModelAttribute ExpenseRequest expense) {
        service.saveExpense(expense);
        return "redirect:/";
    }

}
