package com.irawan.expensetracker.service;

import com.irawan.expensetracker.dto.ExpenseRequest;
import com.irawan.expensetracker.dto.ExpenseResponse;
import com.irawan.expensetracker.dto.MonthlySummaryResponse;
import com.irawan.expensetracker.entity.Category;
import com.irawan.expensetracker.entity.Expense;
import com.irawan.expensetracker.mapper.ExpenseMapper;
import com.irawan.expensetracker.repository.CategoryRepository;
import com.irawan.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;

    // Constructor Injection
    public ExpenseService(ExpenseRepository expenseRepository,
                          CategoryRepository categoryRepository) {
        this.expenseRepository = expenseRepository;
        this.categoryRepository = categoryRepository;
    }


    public ExpenseResponse createExpense(ExpenseRequest request) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Expense expense = Expense.builder()
                .description(request.getDescription())
                .amount(request.getAmount())
                .date(request.getDate())
                .category(category)
                .build();

        return ExpenseMapper.toResponse(expenseRepository.save(expense));
    }

    public List<ExpenseResponse> getAllExpenses() {
        return expenseRepository.findAll()
                .stream()
                .map(ExpenseMapper::toResponse)
                .toList();
    }



    public Map<String, Double> getTotalPerCategory() {

        return expenseRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(
                        e -> e.getCategory().getName(),
                        Collectors.summingDouble(Expense::getAmount)
                ));
    }

    public Optional<Expense> getLargestExpense() {

        return expenseRepository.findAll()
                .stream()
                .max(Comparator.comparing(Expense::getAmount));
    }


    public List<Object[]> getTop3Categories() {
        return expenseRepository.findTop3Categories();
    }

    public List<MonthlySummaryResponse> getMonthlySummary() {
        return expenseRepository.getMonthlySummary()
                .stream()
                .map(obj -> MonthlySummaryResponse.builder()
                        .month(obj[0].toString().substring(0, 7)) // ambil YYYY-MM
                        .totalAmount(((Number) obj[1]).doubleValue())
                        .build()
                )
                .toList();
    }
}