package com.example.dummyproject.convertors;

import com.example.dummyproject.dtos.expenses.ExpenseCreateRequest;
import com.example.dummyproject.dtos.expenses.ExpenseResponse;
import com.example.dummyproject.models.Expense;
import com.example.dummyproject.models.User;
import org.springframework.stereotype.Service;

@Service
public class ExpenseConvertor {

    public Expense fromCreateRequest(ExpenseCreateRequest request, User user) {
        return Expense.builder()
                .amount(request.amount())
                .description(request.description())
                .date(request.date())
                .category(request.category())
                .user(user)
                .build();
    }

    public ExpenseResponse toResponse(Expense expense) {
        return new ExpenseResponse(
                expense.getId(),
                expense.getAmount(),
                expense.getDescription(),
                expense.getDate(),
                expense.getCategory(),
                expense.getUser() != null ? expense.getUser().getId() : null,
                expense.getCreatedAt(),
                expense.getUpdatedAt()
        );
    }
}
