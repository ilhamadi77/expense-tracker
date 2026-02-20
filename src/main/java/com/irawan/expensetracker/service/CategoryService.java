package com.irawan.expensetracker.service;

import com.irawan.expensetracker.dto.CategoryResponse;
import com.irawan.expensetracker.entity.Category;
import com.irawan.expensetracker.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ObjectMapper objectMapper;

    // 🔥 Constructor Injection (Spring IoC)
    public CategoryService(CategoryRepository categoryRepository, ObjectMapper objectMapper) {
        this.categoryRepository = categoryRepository;
        this.objectMapper = objectMapper;
    }

    public Category createCategory(String name) {
        Category category = Category.builder()
                .name(name)
                .build();

        return categoryRepository.save(category);
    }

    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream().map(objectMapper -> CategoryResponse.builder()
                .name(objectMapper.getName())
                .id(objectMapper.getId())
                .build()
        ).toList();
    }
}
