package com.capstone.cart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.capstone.cart.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {

}
