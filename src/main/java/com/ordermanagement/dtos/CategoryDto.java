package com.ordermanagement.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

import com.ordermanagement.exceptions.RequiredParamException;
import com.ordermanagement.models.Category;

@Data
@NoArgsConstructor
public class CategoryDto {
    private Long categoryId;
    private String name;

    private CategoryDto(Category category){
        this.categoryId = category.getCategoryId();
        this.name = category.getName();
    }

    public static CategoryDto from(Category category){
        return new CategoryDto(category);
    }

    public boolean validateCategory() throws RequiredParamException{
        if(this.name == null || this.name.isBlank()) throw new RequiredParamException("category name is required param");
        this.name = this.name.trim();
        if(this.name.length() < 3) throw new RequiredParamException("name size must be more than 2");
        if(!this.name.matches("[a-zA-Z0-9]+")) throw new RequiredParamException("name should not contain any special character");

        return true;
    }
}
