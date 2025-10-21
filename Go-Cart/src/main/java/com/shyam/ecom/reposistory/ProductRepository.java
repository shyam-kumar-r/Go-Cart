package com.shyam.ecom.reposistory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shyam.ecom.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
