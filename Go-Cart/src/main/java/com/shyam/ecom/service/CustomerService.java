package com.shyam.ecom.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shyam.ecom.entity.Customer;
import com.shyam.ecom.reposistory.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repository;

    public Customer register(Customer customer) {
        return repository.save(customer);
    }

    public Customer findByUsername(String username) {
        return repository.findByUsername(username);
    }

    public Customer findById(Long id) {
        return repository.findById(id).orElse(null);
    }
}
