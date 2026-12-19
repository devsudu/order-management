package com.ordermanagement.models;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Date;

import javax.persistence.Embeddable;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Embeddable
@Entity
@Data
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class CustomerAddress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
    private String name;
    private String city;
    private String state;
    private String country;
    private String pincode;
    @CreatedDate
    private Date createdAt;
    @LastModifiedDate
    private Date updatedAt;

    private CustomerAddress(CustomerAddressBuilder builder){
        this.addressId = builder.getAddressId();
        this.name = builder.getName();
        this.city = builder.getCity();
        this.state = builder.getState();
        this.country = builder.getCountry();
        this.pincode = builder.getPincode();
    }

    public static CustomerAddressBuilder builder(){
        return new CustomerAddressBuilder();
    }

    @Getter
    public static class CustomerAddressBuilder {
        private Long addressId;
        private Customer customer;
        private String name;
        private String city;
        private String State;
        private String country;
        private String pincode;
        private Date createdAt;
        private Date updatedAt;

        public CustomerAddressBuilder setAddressId(Long addressId) {
            this.addressId = addressId;
            return this;
        }
        public CustomerAddressBuilder setCustomer(Customer customer) {
            this.customer = customer;
            return this;
        }
        public CustomerAddressBuilder setName(String name) {
            this.name = name;
            return this;
        }
        public CustomerAddressBuilder setCity(String city) {
            this.city = city;
            return this;
        }
        public CustomerAddressBuilder setState(String state) {
            State = state;
            return this;
        }
        public CustomerAddressBuilder setCountry(String country) {
            this.country = country;
            return this;
        }
        public CustomerAddressBuilder setPincode(String pincode) {
            this.pincode = pincode;
            return this;
        }
        public CustomerAddressBuilder setCreatedAt(Date createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public CustomerAddressBuilder setUpdatedAt(Date updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public CustomerAddress build(){
            return new CustomerAddress(this);
        }
    }
}
