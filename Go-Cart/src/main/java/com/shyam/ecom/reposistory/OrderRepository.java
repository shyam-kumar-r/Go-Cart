package com.shyam.ecom.reposistory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shyam.ecom.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}
