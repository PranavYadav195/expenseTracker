package com.example.ExpensetrackerDemo.service;

import com.example.ExpensetrackerDemo.entity.Expense;

import java.util.List;

public interface ExpenseService {
    List<Expense> getExpenses(String username);
    Expense addExpense(String username, Expense expense);
    void deleteExpense(Long id, String username);
}
