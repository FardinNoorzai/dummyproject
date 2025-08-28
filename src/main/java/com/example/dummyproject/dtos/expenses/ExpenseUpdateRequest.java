package com.example.dummyproject.dtos.expenses;

import com.example.dummyproject.models.ExpenseCategory;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseUpdateRequest(

        @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
        BigDecimal amount,

        @Size(max = 255, message = "Description cannot exceed 255 characters")
        String description,

        LocalDate date,

        ExpenseCategory category

) {}
