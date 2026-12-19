package com.ordermanagement.services;

import java.util.List;

import com.ordermanagement.dtos.CustomerAddressDto;
import com.ordermanagement.models.CustomerAddress;

public interface AddressService {
    CustomerAddress create(CustomerAddressDto customerAddressDto);

    CustomerAddress getById(Long addressId);

    List<CustomerAddress> findAddressByCustomerId(Long customerId);
}