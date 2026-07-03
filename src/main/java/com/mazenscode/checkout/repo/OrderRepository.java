package com.mazenscode.checkout.repo;

import com.mazenscode.checkout.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}