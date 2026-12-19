package com.ordermanagement.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import com.ordermanagement.exceptions.RequiredParamException;

@Data
@NoArgsConstructor
public class GetOrderDto {
    private CustomerDto customerDto;
    private List<SelectedItemDto> selectedItemDtos;

    public boolean validateOrderDto() throws RequiredParamException{
        if(this.customerDto == null || this.customerDto.getCustomerId() == null || this.customerDto.getCustomerId().toString().isBlank() || this.customerDto.getCustomerId().toString().isEmpty()) throw new RequiredParamException("Customer id is required");
        if(this.selectedItemDtos.size() <= 0) throw new RequiredParamException("Please add items");
        return true;
    }
}
