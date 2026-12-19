package com.ordermanagement.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

import com.ordermanagement.exceptions.CustomerNotFoundException;
import com.ordermanagement.models.OrderItem;

@Data
@NoArgsConstructor
public class OrderItemDto {
    private Long orderItemId;
    private ItemDto itemDto;
    private Integer quantity;
    private Date createdAt;
    private Date updatedAt;

    private OrderItemDto(OrderItem orderItem) throws CustomerNotFoundException{
        this.orderItemId = orderItem.getOrderItemId();
        this.itemDto = ItemDto.from(orderItem.getItem());
        this.quantity = orderItem.getQuantity();
        this.createdAt = orderItem.getCreatedAt();
        this.updatedAt = orderItem.getUpdatedAt();
    }

    public static OrderItemDto from(OrderItem orderItem) throws CustomerNotFoundException{
        return new OrderItemDto(orderItem);
    }
}
