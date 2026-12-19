package com.ordermanagement.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

import com.ordermanagement.exceptions.RequiredParamException;
import com.ordermanagement.models.Item;

@Data
@NoArgsConstructor
public class ItemDto {
    private Long itemId;
    private String name;
    private CategoryDto categoryDto;
    private Double price;
    private Integer quantity;
    private Date createdAt;
    private Date updatedAt;

    private ItemDto(Item item){
        this.itemId = item.getItemId();
        this.name = item.getName();
        // this.category = item.getCategory();
        if (item.getCategory() != null) {
            this.categoryDto = CategoryDto.from(item.getCategory());
        }
        this.price = item.getPrice();
        this.quantity = item.getQuantity();
        this.createdAt = item.getCreatedAt();
        this.updatedAt = item.getUpdatedAt();
    }

    public static ItemDto from(Item item){
        return new ItemDto(item);
    }

    public boolean validateItemDto() throws RequiredParamException{
        if(this.name == null || this.name.isBlank()) throw new RequiredParamException("name is required param");
        this.name = this.name.trim();
        if(this.name.length() < 3) throw new RequiredParamException("name size must be more than 2");
        if(!this.name.matches("[a-zA-Z0-9]+")) throw new RequiredParamException("name should not contain any special character");

        if(this.price == null) throw new RequiredParamException("price is required param");

        if(this.quantity == null || this.quantity < 0) throw new RequiredParamException("quantity is required param");

        return true;
    }
}
