package com.ordermanagement.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SelectedItemDto {
    private ItemDto itemDto;
    private Integer quantity;

    private SelectedItemDto(ItemDto itemDto){
        this.itemDto = itemDto;
        this.quantity = itemDto.getQuantity();
    }

    public static SelectedItemDto from(ItemDto itemDto){
        return new SelectedItemDto(itemDto);
    }
}

