package com.ordermanagement.services.implementations;


import com.ordermanagement.dtos.OrderItemDto;
import com.ordermanagement.exceptions.OrderItemNotFoundException;
import com.ordermanagement.models.Item;
import com.ordermanagement.models.Order;
import com.ordermanagement.models.OrderItem;
import com.ordermanagement.repositories.OrderItemRepository;
import com.ordermanagement.services.OrderItemService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderItemServiceImpl implements OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Override
    public OrderItem createItem(OrderItemDto orderItemDto) {
        OrderItem orderItemToSave = OrderItem.builder()
            .setItem(Item.builder().populateAllFields(orderItemDto.getItemDto()).build())
            .setOrder(Order.builder().setOrderId(orderItemDto.getOrderItemId()).build())
            .setQuantity(orderItemDto.getQuantity())
            .build();
        return orderItemRepository.save(orderItemToSave);
    }

    @Override
    public OrderItem getById(Long orderItemId) throws Exception {
        return orderItemRepository.findById(orderItemId).orElseThrow(() -> new OrderItemNotFoundException("OrderItem with id "+orderItemId+" does not exist"));
    }
    
}
