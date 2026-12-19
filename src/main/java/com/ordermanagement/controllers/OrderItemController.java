package com.ordermanagement.controllers;

import com.ordermanagement.dtos.OrderItemDto;
import com.ordermanagement.exceptions.CustomerNotFoundException;
import com.ordermanagement.models.OrderItem;
import com.ordermanagement.services.OrderItemService;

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
@RequestMapping("/api/v1/order-item")
public class OrderItemController {
    @Autowired
    private OrderItemService orderItemService;

    @PostMapping
    public ResponseEntity<OrderItemDto> create(@RequestBody OrderItemDto orderItemDto) throws CustomerNotFoundException{
        OrderItem newOrderItem = orderItemService.createItem(orderItemDto);
        OrderItemDto itemDtoRes = OrderItemDto.from(newOrderItem);
        return new ResponseEntity<OrderItemDto>(itemDtoRes, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<OrderItemDto> getById(@RequestParam("id") Long orderItemId) throws Exception{
        OrderItem orderItem = orderItemService.getById(orderItemId);
        OrderItemDto orderItemDtoRes = OrderItemDto.from(orderItem);
        return new ResponseEntity<OrderItemDto>(orderItemDtoRes, HttpStatus.OK);
    }
}

