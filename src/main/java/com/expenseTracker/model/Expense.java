package com.expenseTracker.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "expense")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // <- primary key + auto-generated
    private Long id;

    private BigDecimal amount;
    private String description;
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private ExpenseCategory category;

    public Expense() {}

    public Expense(BigDecimal amount, String description, LocalDate date, ExpenseCategory category) {
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.category = category;
    }

    // --- id ---
    public Long getId() {
        return id;
    }

    // needed so Spring/Thymeleaf can bind the id on edit forms
    public void setId(Long id) {
        this.id = id;
    }

    // --- other fields ---
    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public ExpenseCategory getCategory() {
        return category;
    }

    public void setCategory(ExpenseCategory category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Expense{" +
                "id=" + id +
                ", amount=" + amount +
                ", description='" + description + '\'' +
                ", date=" + date +
                ", category=" + category +
                '}';
    }
}
