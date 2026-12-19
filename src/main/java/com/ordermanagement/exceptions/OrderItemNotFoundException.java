package com.ordermanagement.exceptions;

public class OrderItemNotFoundException extends Exception {
    public OrderItemNotFoundException(String message){
        super(message);
    }
}