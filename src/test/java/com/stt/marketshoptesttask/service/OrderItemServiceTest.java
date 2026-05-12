package com.stt.marketshoptesttask.service;

import com.stt.marketshoptesttask.entity.Order;
import com.stt.marketshoptesttask.entity.OrderItem;
import com.stt.marketshoptesttask.entity.Product;
import com.stt.marketshoptesttask.repository.OrderItemsRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderItemServiceTest {

    @Mock
    private OrderItemsRepository repository;

    @InjectMocks
    private OrderItemService orderItemService;

    @Test
    void createOrderItem() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Milk");
        Order order = new Order();
        order.setId(1L);
        order.setUserName("Nikita");
        OrderItem orderItem = new OrderItem();
        orderItem.setId(1L);
        orderItem.setProduct(product);
        orderItem.setOrder(order);
        orderItem.setQuantity(5);
        when(repository.save(any(OrderItem.class)))
                .thenReturn(orderItem);
        Long result = orderItemService.createOrderItem(product, order, 5);
        assertEquals(1L, result);

        verify(repository).save(any(OrderItem.class));
    }

    @Test
    void updateOrderItem() {
        Product oldProduct = new Product();
        oldProduct.setName("Milk");
        Product newProduct = new Product();
        newProduct.setName("Bread");
        OrderItem orderItem = new OrderItem();
        orderItem.setId(1L);
        orderItem.setProduct(oldProduct);
        orderItem.setQuantity(2);
        when(repository.findById(1L))
                .thenReturn(Optional.of(orderItem));
        orderItemService.updateOrderItem(1L, 10, newProduct);
        assertEquals(10, orderItem.getQuantity());
        assertEquals("Bread", orderItem.getProduct().getName());
        verify(repository).save(orderItem);
    }

    @Test
    void shouldNotUpdateIfOrderItemNotFound() {
        Product product = new Product();
        when(repository.findById(1L))
                .thenReturn(Optional.empty());
        orderItemService.updateOrderItem(1L, 5, product);
        verify(repository, never())
                .save(any(OrderItem.class));
    }

    @Test
    void showPopularProducts() {
        Product product = new Product();
        product.setName("Milk");
        List<Object[]> stats = new ArrayList<>();
        stats.add(new Object[]{product, 15L});
        when(repository.findMostPopularProducts())
                .thenReturn(stats);
        orderItemService.showPopularProducts();
        verify(repository).findMostPopularProducts();
    }
}