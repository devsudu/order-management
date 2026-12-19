package com.ordermanagement.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.ToString;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Getter
@ToString
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;
    @NonNull
    private String name;
    private String email;
    @NonNull
    private String phone;
    @ElementCollection
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CustomerAddress> customerAddress;
    @CreatedDate
    private Date createdAt;
    @LastModifiedDate
    private Date updatedAt;

    // use this for creating new customers
    private Customer(CustomerBuilder customerBuilder){
        this.customerId = customerBuilder.getCustomerId();
        this.name = customerBuilder.getName();
        this.email = customerBuilder.getEmail();
        this.phone = customerBuilder.getPhone();
        this.customerAddress = customerBuilder.getCustomerAddress();
    }

    public static CustomerBuilder builder(){
        return new CustomerBuilder();
    }

    @Getter
    public static class CustomerBuilder{
        private Long customerId;
        private String name;
        private String email;
        private String phone;
        private List<CustomerAddress> customerAddress;

        public CustomerBuilder setCustomerId(Long customerId) {
            this.customerId = customerId;
            return this;
        }

        public CustomerBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public CustomerBuilder setEmail(String email) {
            this.email = email;
            return this;
        }

        public CustomerBuilder setPhone(String phone) {
            this.phone = phone;
            return this;
        }

        public CustomerBuilder setCustomerAddress(List<CustomerAddress> customerAddress) {
            this.customerAddress = customerAddress;
            return this;
        }

        public CustomerBuilder setAllFields(Customer customer) {
            this.setCustomerId(customer.getCustomerId());
            this.setName(customer.getName());
            this.setEmail(customer.getEmail());
            this.setPhone(customer.getPhone());
            this.setCustomerAddress(new ArrayList<>(customer.getCustomerAddress()));
            return this;
        }

        public Customer build(){
            return new Customer(this);
        }
    }
}
