package com.stt.marketshoptesttask.repository;

import com.stt.marketshoptesttask.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderItemsRepository extends JpaRepository<OrderItem, Long> {
    @Query("""
    SELECT oi.product, SUM(oi.quantity)
    FROM OrderItem oi
    GROUP BY oi.product
    ORDER BY SUM(oi.quantity) DESC
""")
    List<Object[]> findMostPopularProducts();
}
