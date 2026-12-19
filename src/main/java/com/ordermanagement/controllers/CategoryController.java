package com.ordermanagement.controllers;

import com.ordermanagement.dtos.CategoryDto;
import com.ordermanagement.exceptions.RequiredParamException;
import com.ordermanagement.models.Category;
import com.ordermanagement.services.CategoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(@RequestBody CategoryDto categoryDto) throws RequiredParamException{
        categoryDto.validateCategory();
        Category newCategory = categoryService.createCategory(categoryDto);
        CategoryDto categoryDtoRes = CategoryDto.from(newCategory);
        return new ResponseEntity<CategoryDto>(categoryDtoRes, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<CategoryDto> getCategoryById(@RequestParam("id") Long categoryId){
        Category category = categoryService.getCategoryById(categoryId);
        CategoryDto categoryDtoRes = CategoryDto.from(category);
        return new ResponseEntity<CategoryDto>(categoryDtoRes, HttpStatus.OK);
    }

    @GetMapping("/{name}")
    public ResponseEntity<CategoryDto> getCategoryByName(@PathVariable("name") String name){
        Category category = categoryService.getCategoryByName(name);
        CategoryDto categoryDtoRes = CategoryDto.from(category);
        return new ResponseEntity<CategoryDto>(categoryDtoRes, HttpStatus.OK);
    }
}