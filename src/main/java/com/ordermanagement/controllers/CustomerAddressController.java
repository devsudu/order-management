package com.ordermanagement.controllers;

import com.ordermanagement.dtos.CustomerAddressDto;
import com.ordermanagement.exceptions.RequiredParamException;
import com.ordermanagement.models.CustomerAddress;
import com.ordermanagement.services.AddressService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/address")
public class CustomerAddressController {
    @Autowired
    private AddressService addressService;

    @PostMapping("/")
    public ResponseEntity<CustomerAddressDto> create(@RequestBody CustomerAddressDto customerAddressDto) throws RequiredParamException{
        customerAddressDto.validateCustomerAddress();
        CustomerAddress newCustomerAddress = addressService.create(customerAddressDto);
        CustomerAddressDto customerAddressDtoRes = CustomerAddressDto.from(newCustomerAddress);
        return new ResponseEntity<CustomerAddressDto>(customerAddressDtoRes, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<CustomerAddressDto> getCustomerById(@RequestParam("id") Long categoryId){
        CustomerAddress customerAddress = addressService.getById(categoryId);
        CustomerAddressDto customerAddressDtoRes = CustomerAddressDto.from(customerAddress);
        return new ResponseEntity<CustomerAddressDto>(customerAddressDtoRes, HttpStatus.OK);
    }
}