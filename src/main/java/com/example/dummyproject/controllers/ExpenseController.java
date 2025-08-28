package com.example.dummyproject.controllers;

import com.example.dummyproject.dtos.expenses.ExpenseCreateRequest;
import com.example.dummyproject.dtos.expenses.ExpenseResponse;
import org.springframework.web.bind.annotation.RestController;

import com.example.dummyproject.exceptions.ResourceNotFoundException;
import com.example.dummyproject.services.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<ExpenseResponse> createExpense(@RequestBody @Valid ExpenseCreateRequest request)
            throws ResourceNotFoundException {
        ExpenseResponse response = expenseService.createExpense(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ExpenseResponse>> getAllExpenses() throws ResourceNotFoundException {
        List<ExpenseResponse> expenses = expenseService.getAllExpenses();
        return ResponseEntity.ok(expenses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponse> getExpenseById(@PathVariable String id)
            throws ResourceNotFoundException {
        ExpenseResponse expense = expenseService.getAllExpenses().stream()
                .filter(e -> e.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Expense", "Expense not found"));
        return ResponseEntity.ok(expense);
    }
}
