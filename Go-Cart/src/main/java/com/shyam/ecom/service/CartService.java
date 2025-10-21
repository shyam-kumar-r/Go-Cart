package com.shyam.ecom.service;

import java.util.List;

import com.shyam.ecom.entity.CartItem;

public interface CartService {
    List<CartItem> getCartItems(Long customerId);
    void addToCart(Long customerId, Long productId, int quantity);
    boolean placeOrder(Long customerId, String address);
}
