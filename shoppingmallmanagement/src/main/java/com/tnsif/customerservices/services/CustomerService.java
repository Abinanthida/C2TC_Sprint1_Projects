package com.tnsif.customerservices.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tnsif.customerservices.entity.Customer;
import com.tnsif.customerservices.repositories.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repo;

    public List<Customer> listAll() {
        return repo.findAll();
    }

    public void save(Customer customer) {
        repo.save(customer);
    }

    public Customer get(Integer id) {
        return repo.findById(id).orElseThrow();
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }

    public void update(Customer customer) {
        repo.save(customer);
    }
}
