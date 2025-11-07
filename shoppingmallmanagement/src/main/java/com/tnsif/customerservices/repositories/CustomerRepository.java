package com.tnsif.customerservices.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.customerservices.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}
