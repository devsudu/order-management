package com.ordermanagement.services.implementations;

import java.util.Optional;
import java.util.stream.Collectors;

import com.ordermanagement.dtos.CustomerDto;
import com.ordermanagement.exceptions.CustomerNotFoundException;
import com.ordermanagement.models.Customer;
import com.ordermanagement.models.CustomerAddress;
import com.ordermanagement.repositories.CustomerRepository;
import com.ordermanagement.services.CustomerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Customer create(CustomerDto customerDto) {
        Customer newCustomer = Customer.builder()
            .setName(customerDto.getName())
            .setEmail(customerDto.getEmail())
            .setPhone(customerDto.getPhone())
            .setCustomerAddress(
                customerDto.getCustomerAddressDtos().stream().map(customerAddressDto -> CustomerAddress.builder()
                .setName(customerDto.getCustomerAddressDtos().get(0).getName())
                .setCity(customerDto.getCustomerAddressDtos().get(0).getCity())
                .setState(customerDto.getCustomerAddressDtos().get(0).getState())
                .setCountry(customerDto.getCustomerAddressDtos().get(0).getCountry())
                .setPincode(customerDto.getCustomerAddressDtos().get(0).getPincode())
                .build()).collect(Collectors.toList())
            )
            .build();
        
        return customerRepository.save(newCustomer);
    }

    @Override
    public Customer getByCustomerId(Long customerId) throws CustomerNotFoundException {
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new CustomerNotFoundException("Customer with id "+customerId+" does not exists"));
        return customer;
    }

    @Override
    public Customer getByEmail(String email) {
        Optional<Customer> optionalCustomer = customerRepository.findByEmail(email);
        return optionalCustomer.orElseThrow(null);
    }

    @Override
    public Customer getByPhone(String phoneNo) {
        Optional<Customer> optionalCustomer = customerRepository.findByPhone(phoneNo);
        return optionalCustomer.orElseThrow(null);
    }

    @Override
    public Customer updateNameById(Long customerId, String name) throws CustomerNotFoundException {
        Optional<Customer> optionalCustomer = customerRepository.findById(customerId);
        Customer fetchedCustomer = optionalCustomer.get();
        if(fetchedCustomer == null) throw new CustomerNotFoundException("Customer not found with id "+customerId);
        Customer customerToSave = Customer.builder().setAllFields(fetchedCustomer).setName(name).build();
        return customerRepository.save(customerToSave);
    }

    @Override
    public Customer updateNameByEmail(String email, String name) throws CustomerNotFoundException {
        Optional<Customer> optionalCustomer = customerRepository.findByEmail(email);
        Customer fetchedCustomer = optionalCustomer.get();
        if(fetchedCustomer == null) throw new CustomerNotFoundException("Customer not found with email "+email);
        Customer customerToSave = Customer.builder().setAllFields(fetchedCustomer).setName(name).build();
        return customerRepository.save(customerToSave);
    }
    
}
