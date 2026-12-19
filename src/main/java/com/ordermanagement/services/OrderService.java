package com.ordermanagement.services;

import com.ordermanagement.dtos.GetOrderDto;
import com.ordermanagement.exceptions.CustomerNotFoundException;
import com.ordermanagement.exceptions.OrderNotFoundException;
import com.ordermanagement.models.Order;

public interface OrderService {
    Order createOrder(GetOrderDto getOrderDto) throws CustomerNotFoundException;

    Order getById(Long orderId) throws OrderNotFoundException;    
}