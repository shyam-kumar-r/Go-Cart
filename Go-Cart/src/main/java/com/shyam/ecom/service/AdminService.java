package com.shyam.ecom.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shyam.ecom.entity.Admin;
import com.shyam.ecom.reposistory.AdminRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository repository;

    public Admin register(Admin admin) {
        return repository.save(admin);
    }

    public Admin findByUsername(String username) {
        return repository.findByUsername(username);
    }
}

