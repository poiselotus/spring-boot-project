package com.marcel.order.repository;
import com.marcel.order.entity.Order;

 import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository
        extends JpaRepository<Order, Long> {
}
