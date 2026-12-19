package com.ordermanagement.services;

import com.ordermanagement.dtos.CustomerDto;
import com.ordermanagement.exceptions.CustomerNotFoundException;
import com.ordermanagement.models.Customer;

public interface CustomerService {
    Customer create(CustomerDto customerDto);

    Customer getByCustomerId(Long customerId) throws CustomerNotFoundException;

    Customer getByEmail(String email);

    Customer getByPhone(String phoneNo);

    Customer updateNameById(Long customerId, String name) throws CustomerNotFoundException;

    Customer updateNameByEmail(String email, String name) throws CustomerNotFoundException;
}