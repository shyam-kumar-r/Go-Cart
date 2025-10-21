package com.shyam.ecom.reposistory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shyam.ecom.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    Admin findByUsername(String username);
}
