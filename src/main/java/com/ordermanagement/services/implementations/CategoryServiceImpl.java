package com.ordermanagement.services.implementations;

import java.util.Optional;

import com.ordermanagement.dtos.CategoryDto;
import com.ordermanagement.models.Category;
import com.ordermanagement.repositories.CategoryRepository;
import com.ordermanagement.services.CategoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Category createCategory(CategoryDto categoryDto) {
        Category newCategory = Category.builder()
            .setName(categoryDto.getName())
            .build();
        
        return categoryRepository.save(newCategory);
    }

    @Override
    public Category getCategoryById(Long categoryId) {
        Optional<Category> optionalCategory = categoryRepository.findById(categoryId);
        return optionalCategory.orElse(null);
    }

    @Override
    public Category getCategoryByName(String name) {
        Optional<Category> optionalCategory = categoryRepository.findByName(name);
        return optionalCategory.orElse(null);
    }
    
}
