package com.tnsif.customerservices.controller;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.tnsif.customerservices.entity.Customer;
import com.tnsif.customerservices.services.CustomerService;
import jakarta.persistence.NoResultException;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService service;

    @GetMapping
    public List<Customer> list() {
        return service.listAll();
    }

    @PostMapping
    public void add(@RequestBody Customer customer) {
        service.save(customer);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> get(@PathVariable Integer id) {
        try {
            Customer customer = service.get(id);
            return new ResponseEntity<>(customer, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable Integer id, @RequestBody Customer updatedCustomer) {
        try {
            Customer exist = service.get(id);
            exist.setCustomerName(updatedCustomer.getCustomerName());
            exist.setCity(updatedCustomer.getCity());
            exist.setPhone(updatedCustomer.getPhone());
            exist.setEmail(updatedCustomer.getEmail());
            exist.setPurchaseDetails(updatedCustomer.getPurchaseDetails());
            service.update(exist);
            return new ResponseEntity<>(exist, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
