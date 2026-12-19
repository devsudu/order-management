package com.ordermanagement.services;

import com.ordermanagement.dtos.OrderItemDto;
import com.ordermanagement.models.OrderItem;

public interface OrderItemService {
    OrderItem createItem(OrderItemDto orderItemDto);

    OrderItem getById(Long orderItemId) throws Exception;
}