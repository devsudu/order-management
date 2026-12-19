package com.ordermanagement.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

import com.ordermanagement.exceptions.RequiredParamException;
import com.ordermanagement.models.Customer;
import com.ordermanagement.models.CustomerAddress;

@Data
@NoArgsConstructor
public class CustomerAddressDto {
    private Long addressId;
    private Customer customer;
    private String name;
    private String city;
    private String state;
    private String country;
    private String pincode;
    private Date createdAt;
    private Date updatedAt;

    private CustomerAddressDto(CustomerAddress customerAddress){
        this.addressId = customerAddress.getAddressId();
        this.customer = customerAddress.getCustomer();
        this.name = customerAddress.getName();
        this.city = customerAddress.getCity();
        this.state = customerAddress.getState();
        this.country = customerAddress.getCountry();
        this.pincode = customerAddress.getPincode();
        this.createdAt = customerAddress.getCreatedAt();
        this.updatedAt = customerAddress.getUpdatedAt();
    }

    public static CustomerAddressDto from(CustomerAddress customerAddress){
        return new CustomerAddressDto(customerAddress);
    }

    public boolean validateCustomerAddress() throws RequiredParamException{
        if(this.name == null || this.name.isBlank()) throw new RequiredParamException("name is required param");
        this.name = this.name.trim();
        if(this.name.length() < 3) throw new RequiredParamException("name size must be more than 2");
        if(this.name.matches("[a-zA-Z0-9]+")) throw new RequiredParamException("name should not contain any special character");

        if(this.city == null || this.city.isBlank()) throw new RequiredParamException("city is required param");
        this.city = this.city.trim();
        if(this.city.length() < 3) throw new RequiredParamException("city size must be more than 2");
        if(this.city.matches("[a-zA-Z0-9]+")) throw new RequiredParamException("city should not contain any special character");

        if(this.state == null || this.state.isBlank()) throw new RequiredParamException("state is required param");
        this.state = this.state.trim();
        if(this.state.length() < 3) throw new RequiredParamException("state size must be more than 2");
        if(this.state.matches("[a-zA-Z0-9]+")) throw new RequiredParamException("state should not contain any special character");

        if(this.country == null || this.country.isBlank()) throw new RequiredParamException("country is required param");
        this.country = this.country.trim();
        if(this.country.length() < 3) throw new RequiredParamException("country size must be more than 2");
        
        if(this.pincode == null || this.pincode.isBlank()) throw new RequiredParamException("pincode is required param");
        this.pincode = this.pincode.trim();
        if(this.pincode.length() < 6) throw new RequiredParamException("pincode size must be more than 5");
        if(this.pincode.matches("[0-9]+")) throw new RequiredParamException("pincode should not contain any special character");

        return true;
    }
}
