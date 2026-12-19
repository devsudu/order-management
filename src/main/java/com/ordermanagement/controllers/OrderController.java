package com.ordermanagement.controllers;

import com.ordermanagement.dtos.GetOrderDto;
import com.ordermanagement.dtos.OrderDto;
import com.ordermanagement.exceptions.CustomerNotFoundException;
import com.ordermanagement.exceptions.OrderNotFoundException;
import com.ordermanagement.exceptions.RequiredParamException;
import com.ordermanagement.models.Order;
import com.ordermanagement.services.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/v1/order")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderDto> create(@RequestBody GetOrderDto getOrderDto) throws CustomerNotFoundException, RequiredParamException{
        getOrderDto.validateOrderDto();
        Order newOrder = orderService.createOrder(getOrderDto);
        OrderDto orderDtoRes = OrderDto.from(newOrder);
        return new ResponseEntity<OrderDto>(orderDtoRes, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<OrderDto> getById(@RequestParam("id") Long orderId) throws OrderNotFoundException, CustomerNotFoundException, RequiredParamException{
        String id = orderId.toString();
        if(id.isBlank() || id.isEmpty()) throw new RequiredParamException("OrderId is required param");
        Order order = orderService.getById(orderId);
        OrderDto orderDtoRes = OrderDto.from(order);
        return new ResponseEntity<OrderDto>(orderDtoRes, HttpStatus.OK);
    }
}

