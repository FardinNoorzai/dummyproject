package com.example.dummyproject.dtos.expenses;

import com.example.dummyproject.models.ExpenseCategory;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseCreateRequest(

        @NotNull(message = "Amount is required")
        @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
        BigDecimal amount,

        @NotBlank(message = "Description is required")
        @Size(max = 255, message = "Description cannot exceed 255 characters")
        String description,

        @NotNull(message = "Expense date is required")
        LocalDate date,

        @NotNull(message = "Category is required")
        ExpenseCategory category

) {}
