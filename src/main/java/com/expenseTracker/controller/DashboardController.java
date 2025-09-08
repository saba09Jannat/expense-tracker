package com.expenseTracker.controller;

import com.expenseTracker.model.Expense;
import com.expenseTracker.model.ExpenseCategory;
import com.expenseTracker.repository.ExpenseRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Comparator;
import java.util.stream.Collectors;

@Controller
public class DashboardController {

    private final ExpenseRepository expenseRepository;

    public DashboardController(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        List<Expense> expenses = expenseRepository.findAll();

        // Sort by date (latest first)
        expenses.sort(Comparator.comparing(Expense::getDate).reversed());

        // Total expenses
        BigDecimal totalExpenses = expenses.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Current month expenses
        YearMonth currentMonth = YearMonth.now();
        BigDecimal monthlyExpenses = expenses.stream()
                .filter(e -> YearMonth.from(e.getDate()).equals(currentMonth))
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Group by category (for pie chart)
        Map<String, BigDecimal> categoryTotals = expenses.stream()
                .collect(Collectors.groupingBy(
                        e -> e.getCategory().getDisplayName(), // use displayName instead of enum name
                        Collectors.mapping(Expense::getAmount,
                                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))
                ));

        // Add attributes to model
        model.addAttribute("expenses", expenses);
        model.addAttribute("totalExpenses", totalExpenses);
        model.addAttribute("monthlyExpenses", monthlyExpenses);
        model.addAttribute("currentMonth", currentMonth.getMonth().toString());
        model.addAttribute("categoryTotals", categoryTotals);

        // Needed for "Add Expense" dropdown
        model.addAttribute("categories", ExpenseCategory.values());

        return "dashboard"; // loads dashboard.html
    }
}
