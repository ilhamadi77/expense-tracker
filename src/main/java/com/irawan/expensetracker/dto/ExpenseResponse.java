package com.irawan.expensetracker.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class ExpenseResponse {

    private Long id;
    private String description;
    private Double amount;
    private LocalDate date;
    private String categoryName;
}