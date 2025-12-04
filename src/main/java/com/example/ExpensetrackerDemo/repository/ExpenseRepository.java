package com.example.ExpensetrackerDemo.repository;

import java.util.List;

import com.example.ExpensetrackerDemo.entity.Expense;
import com.example.ExpensetrackerDemo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByUser(User user);
}
