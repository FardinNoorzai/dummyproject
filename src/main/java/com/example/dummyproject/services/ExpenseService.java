package com.example.dummyproject.services;

import com.example.dummyproject.convertors.ExpenseConvertor;
import com.example.dummyproject.dtos.expenses.ExpenseCreateRequest;
import com.example.dummyproject.dtos.expenses.ExpenseResponse;
import com.example.dummyproject.exceptions.ResourceNotFoundException;
import com.example.dummyproject.models.Expense;
import com.example.dummyproject.models.User;
import com.example.dummyproject.repositories.ExpenseRepository;
import com.example.dummyproject.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final ExpenseConvertor expenseConvertor;

    public com.example.dummyproject.dtos.expenses.ExpenseResponse createExpense(ExpenseCreateRequest request) throws ResourceNotFoundException {
        User currentUser = getCurrentUser();
        Expense expense = expenseConvertor.fromCreateRequest(request, currentUser);
        Expense saved = expenseRepository.save(expense);
        return expenseConvertor.toResponse(saved);
    }

    public List<ExpenseResponse> getAllExpenses() throws ResourceNotFoundException {
        User currentUser = getCurrentUser();
        List<Expense> expenses = expenseRepository.findByUserId(currentUser.getId());
        return expenses.stream()
                .map(expenseConvertor::toResponse)
                .collect(Collectors.toList());
    }

    private User getCurrentUser() throws ResourceNotFoundException {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email;

        if (principal instanceof UserDetails userDetails) {
            email = userDetails.getUsername();
        } else if (principal instanceof String username) {
            email = username;
        } else {
            throw new ResourceNotFoundException("User", "Cannot determine authenticated user");
        }

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "Authenticated user not found"));
    }
}
