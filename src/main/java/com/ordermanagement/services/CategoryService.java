package com.ordermanagement.services;

import com.ordermanagement.dtos.CategoryDto;
import com.ordermanagement.models.Category;

public interface CategoryService {
    Category createCategory(CategoryDto categoryDto);

    Category getCategoryById(Long categoryId);
    
    Category getCategoryByName(String name);
}