package com.ordermanagement.repositories;

import java.util.List;

import com.ordermanagement.models.CustomerAddress;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<CustomerAddress, Long> {
    List<CustomerAddress> findByCustomer_CustomerId(Long customerId);
}