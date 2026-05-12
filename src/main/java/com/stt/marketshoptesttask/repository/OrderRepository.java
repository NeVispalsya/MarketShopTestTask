package com.stt.marketshoptesttask.repository;

import com.stt.marketshoptesttask.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
