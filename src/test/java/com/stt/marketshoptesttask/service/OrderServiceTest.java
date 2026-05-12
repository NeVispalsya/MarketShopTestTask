package com.stt.marketshoptesttask.service;

import com.stt.marketshoptesttask.entity.Order;
import com.stt.marketshoptesttask.repository.OrderRepository;
import com.stt.marketshoptesttask.status.OrderStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository repository;

    @InjectMocks
    private OrderService orderService;

    @Test
    void createdOrder() {
        Order order = new Order();
        order.setId(1L);
        order.setUserName("Nikita");
        order.setStatus(OrderStatus.created);
        when(repository.save(any(Order.class)))
                .thenReturn(order);
        Order result = orderService.createdOrder("Nikita");
        assertEquals("Nikita", result.getUserName());
        assertEquals(OrderStatus.created, result.getStatus());
        verify(repository).save(any(Order.class));
    }

    @Test
    void getOrderById() {
        Order order = new Order();
        order.setId(1L);
        order.setUserName("Alex");
        when(repository.findById(1L))
                .thenReturn(Optional.of(order));
        Order result = orderService.getOrderById(1L);
        assertEquals("Alex", result.getUserName());
    }

    @Test
    void getAllOrders() {
        Order order1 = new Order();
        order1.setId(1L);
        order1.setUserName("Nikita");
        Order order2 = new Order();
        order2.setId(2L);
        order2.setUserName("Alex");
        List<Order> orders = List.of(order1, order2);
        when(repository.findAll())
                .thenReturn(orders);
        List<Order> result = orderService.getAllOrders();
        assertEquals(2, result.size());
    }

    @Test
    void deletedOrderById() {
        when(repository.existsById(1L))
                .thenReturn(true);
        orderService.deletedOrderById(1L);
        verify(repository).deleteById(1L);
    }
}