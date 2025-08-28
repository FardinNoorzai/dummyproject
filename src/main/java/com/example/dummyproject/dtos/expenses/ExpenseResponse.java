package com.example.dummyproject.dtos.expenses;

import com.example.dummyproject.models.ExpenseCategory;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

public record ExpenseResponse(

        String id,
        BigDecimal amount,
        String description,
        LocalDate date,
        ExpenseCategory category,
        String userId,
        Instant createdAt,
        Instant updatedAt

) {}
