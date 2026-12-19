package com.ordermanagement.controllers;

import com.ordermanagement.dtos.CustomerDto;
import com.ordermanagement.exceptions.CustomerNotFoundException;
import com.ordermanagement.exceptions.RequiredParamException;
import com.ordermanagement.models.Customer;
import com.ordermanagement.services.CustomerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @PostMapping
    public ResponseEntity<CustomerDto> createCustomer(@RequestBody CustomerDto customerDto) throws RequiredParamException, CustomerNotFoundException{
        customerDto.validateCustomer();
        Customer newCustomer = customerService.create(customerDto);
        CustomerDto customerDtoRes = CustomerDto.from(newCustomer);
        return new ResponseEntity<CustomerDto>(customerDtoRes, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<CustomerDto> getCustomerById(@RequestParam("id") Long customerId) throws CustomerNotFoundException{
        Customer customer = customerService.getByCustomerId(customerId);
        CustomerDto customerDtoRes = CustomerDto.from(customer);
        return new ResponseEntity<CustomerDto>(customerDtoRes, HttpStatus.OK);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<CustomerDto> getCustomerByEmail(@PathVariable("email") String email) throws CustomerNotFoundException{
        Customer customer = customerService.getByEmail(email);
        CustomerDto customerDtoRes = CustomerDto.from(customer);
        return new ResponseEntity<CustomerDto>(customerDtoRes, HttpStatus.OK);
    }

    @GetMapping("/phone/{phoneNo}")
    public ResponseEntity<CustomerDto> getCustomerByPhoneNo(@PathVariable("phoneNo") String phoneNo) throws CustomerNotFoundException{
        Customer customer = customerService.getByPhone(phoneNo);
        CustomerDto customerDtoRes = CustomerDto.from(customer);
        return new ResponseEntity<CustomerDto>(customerDtoRes, HttpStatus.OK);
    }

    @PatchMapping("/id/{id}/name/{name}")
    public ResponseEntity<CustomerDto> editNameById(@PathVariable("id") Long customerId, @PathVariable("name") String name) throws CustomerNotFoundException{
        Customer customer = customerService.updateNameById(customerId, name);
        CustomerDto customerDtoRes = CustomerDto.from(customer);
        return new ResponseEntity<CustomerDto>(customerDtoRes, HttpStatus.OK);
    }

    @PatchMapping("/email/{email}/name/{name}")
    public ResponseEntity<CustomerDto> editNameByEmail(@PathVariable("email") String email, @PathVariable("name") String name) throws CustomerNotFoundException{
        Customer customer = customerService.updateNameByEmail(email, name);
        CustomerDto customerDtoRes = CustomerDto.from(customer);
        return new ResponseEntity<CustomerDto>(customerDtoRes, HttpStatus.OK);
    }
}
