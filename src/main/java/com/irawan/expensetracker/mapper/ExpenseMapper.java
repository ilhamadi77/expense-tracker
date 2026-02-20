package com.irawan.expensetracker.mapper;

import com.irawan.expensetracker.dto.ExpenseResponse;
import com.irawan.expensetracker.entity.Expense;

public class ExpenseMapper {

    public static ExpenseResponse toResponse(Expense expense) {
        return ExpenseResponse.builder()
                .id(expense.getId())
                .description(expense.getDescription())
                .amount(expense.getAmount())
                .date(expense.getDate())
                .categoryName(expense.getCategory().getName())
                .build();
    }
}