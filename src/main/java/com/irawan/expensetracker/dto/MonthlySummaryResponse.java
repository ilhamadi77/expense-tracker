package com.irawan.expensetracker.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MonthlySummaryResponse {
    private String month;
    private Double totalAmount;
}

