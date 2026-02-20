package com.irawan.expensetracker.controller;

import com.irawan.expensetracker.dto.ExpenseRequest;
import com.irawan.expensetracker.dto.ExpenseResponse;
import com.irawan.expensetracker.dto.MonthlySummaryResponse;
import com.irawan.expensetracker.entity.Expense;
import com.irawan.expensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    private final ExpenseService expenseService;

    // Constructor Injection
    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }


    @PostMapping
    public ExpenseResponse createExpense(
            @Valid @RequestBody ExpenseRequest request
            ) {
        return expenseService.createExpense(request);
    }


    @GetMapping
    public List<ExpenseResponse> getAllExpenses() {
        return expenseService.getAllExpenses();
    }


    @GetMapping("/summary/category")
    public Map<String, Double> getTotalPerCategory() {
        return expenseService.getTotalPerCategory();
    }


    @GetMapping("/largest")
    public Optional<Expense> getLargestExpense() {
        return expenseService.getLargestExpense();
    }


    @GetMapping("/top-category")
    public List<Object[]> getTop3Categories() {
        return expenseService.getTop3Categories();
    }

    @GetMapping("/monthly-summary")
    public List<MonthlySummaryResponse> getMonthlySummary() {
        return expenseService.getMonthlySummary();
    }
}
