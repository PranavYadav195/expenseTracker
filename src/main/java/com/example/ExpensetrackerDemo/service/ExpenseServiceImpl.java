package com.example.ExpensetrackerDemo.service;

import com.example.ExpensetrackerDemo.entity.*;
import com.example.ExpensetrackerDemo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    @Autowired private ExpenseRepository expenseRepository;
    @Autowired private UserRepository userRepository;

    @Override
    public List<Expense> getExpenses(String username) {
        User user = userRepository.findByUsername(username).get();
        return expenseRepository.findByUser(user);
    }

    @Override
    public Expense addExpense(String username, Expense expense) {
        User user = userRepository.findByUsername(username).get();
        expense.setUser(user);
        return expenseRepository.save(expense);
    }

    @Override
    public void deleteExpense(Long id, String username) {
        expenseRepository.deleteById(id);
    }

    // Update expense
//    public Expense updateExpense(Long id, Expense updatedExpense, String username) {
//        User user = userRepository.findByUsername(username).orElseThrow(() ->
//                new RuntimeException("User not found"));
//
//        Expense expense = expenseRepository.findById(id).orElseThrow(() ->
//                new RuntimeException("Expense not found"));
//
//        if (!expense.getUser().getUsername().equals(username)) {
//            throw new RuntimeException("You can only update your own expenses");
//        }
//
//        // Update fields
//        expense.setAmount(updatedExpense.getAmount());
//        expense.setCategory(updatedExpense.getCategory());
//        expense.setDescription(updatedExpense.getDescription());
//        expense.setDate(updatedExpense.getDate());
//
//        return expenseRepository.save(expense);
//    }

//    @PutMapping("/{id}")
//    public Expense updateExpense(@PathVariable Long id,
//                                 @RequestBody Expense expense,
//                                 Authentication auth) {
//        String username = auth.getName();
//        return expenseService.updateExpense(id, expense, username);
//    }
}