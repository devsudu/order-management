package com.ordermanagement.services.implementations;

import java.util.List;
import java.util.Optional;

import com.ordermanagement.dtos.CustomerAddressDto;
import com.ordermanagement.models.CustomerAddress;
import com.ordermanagement.repositories.AddressRepository;
import com.ordermanagement.services.AddressService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddressServiceImpl implements AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Override
    public CustomerAddress create(CustomerAddressDto customerAddressDto) {
        CustomerAddress newCustomerAddress = CustomerAddress.builder()
            .setName(customerAddressDto.getName())
            .setCity(customerAddressDto.getCity())
            .setState(customerAddressDto.getState())
            .setCountry(customerAddressDto.getCountry())
            .setPincode(customerAddressDto.getPincode())
            .build();
        
        return addressRepository.save(newCustomerAddress);
    }

    @Override
    public CustomerAddress getById(Long addressId) {
        Optional<CustomerAddress> optionalCustomerAddress = addressRepository.findById(addressId);
        return optionalCustomerAddress.orElse(null);
    }

    @Override
    public List<CustomerAddress> findAddressByCustomerId(Long customerId) {
        List<CustomerAddress> customerAddresses = addressRepository.findByCustomer_CustomerId(customerId);
        return customerAddresses;
    }
    
}
