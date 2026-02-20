package com.irawan.expensetracker.controller;

import com.irawan.expensetracker.dto.CategoryResponse;
import com.irawan.expensetracker.entity.Category;
import com.irawan.expensetracker.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    private final CategoryService categoryService;

    // Constructor Injection
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }


    @PostMapping
    public Category createCategory(@RequestParam String name) {
        return categoryService.createCategory(name);
    }


    @GetMapping
    public List<CategoryResponse> getAllCategories() {
        return categoryService.getAllCategories();
    }
}
