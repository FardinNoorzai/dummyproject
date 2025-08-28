package com.example.dummyproject.repositories;

import com.example.dummyproject.models.Expense;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends CrudRepository<Expense, String> {
    List<Expense> findByUserId(String id);
}
