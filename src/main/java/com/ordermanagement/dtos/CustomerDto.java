package com.ordermanagement.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import com.ordermanagement.exceptions.CustomerNotFoundException;
import com.ordermanagement.exceptions.RequiredParamException;
import com.ordermanagement.models.Customer;

@Data
@NoArgsConstructor
public class CustomerDto {
    private Long customerId;
    private String name;
    private String email;
    private String phone;
    private List<CustomerAddressDto> customerAddressDtos = new ArrayList<>();
    private Date createdAt;
    private Date updatedAt;

    private CustomerDto(Customer customer) throws CustomerNotFoundException{
        if(customer == null) throw new CustomerNotFoundException("Customer not found exception");
        this.customerId = customer.getCustomerId();
        this.name = customer.getName();
        this.email = customer.getEmail();
        this.phone = customer.getPhone();
        this.customerAddressDtos = customer.getCustomerAddress().stream().map(customerAddress -> CustomerAddressDto.from(customerAddress)).collect(Collectors.toList());
        // customer.getCustomerAddress() != null ? new ArrayList<>(customer.getCustomerAddress()) : new ArrayList<>();
        this.createdAt = customer.getCreatedAt();
        this.updatedAt = customer.getUpdatedAt();
    }

    public static CustomerDto from(Customer customer) throws CustomerNotFoundException{
        return new CustomerDto(customer);
    }

    public boolean validateCustomer() throws RequiredParamException{
        if(this.name == null || this.name.isBlank()) throw new RequiredParamException("name is required param");
        this.name = this.name.trim();
        if(this.name.length() < 3) throw new RequiredParamException("name size must be more than 2");
        if(this.name.matches("[a-zA-Z0-9]+")) throw new RequiredParamException("name should not contain any special character");

        if(this.email == null || this.email.isBlank()) throw new RequiredParamException("email is required param");
        this.email = this.email.trim();

        if(this.phone == null || this.phone.isBlank()) throw new RequiredParamException("phone number is required param");
        this.phone = this.phone.trim();

        return true;
    }
}
