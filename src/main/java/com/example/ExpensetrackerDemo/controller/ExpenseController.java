package com.example.ExpensetrackerDemo.controller;

import com.example.ExpensetrackerDemo.entity.Expense;
import com.example.ExpensetrackerDemo.service.ExpenseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")
@CrossOrigin(origins = "http://localhost:5173")
public class ExpenseController {

    @Autowired private ExpenseService expenseService;

    @GetMapping
    public List<Expense> getExpenses(Authentication auth) {
        System.out.println("start form here");
        System.out.println(auth);
        return expenseService.getExpenses(auth.getName());
    }

    @PostMapping
    public Expense addExpense(Authentication auth, @RequestBody Expense expense) {
        return expenseService.addExpense(auth.getName(), expense);
    }

    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Long id, Authentication auth) {
        expenseService.deleteExpense(id, auth.getName());
    }
}