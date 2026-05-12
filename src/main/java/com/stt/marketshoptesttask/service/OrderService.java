package com.stt.marketshoptesttask.service;

import com.stt.marketshoptesttask.entity.Order;
import com.stt.marketshoptesttask.repository.OrderRepository;
import com.stt.marketshoptesttask.status.OrderStatus;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repository;

    public Order createdOrder(String userName){
        Order order = new Order();
        order.setUserName(userName);
        order.setStatus(OrderStatus.created);
        System.out.println(userName+"! Your Order created!");
        return repository.save(order);
    }
    public void updateOrder(Long id, String userName){
        Optional<Order> order = repository.findById(id);
        if (order.isPresent()){
            order.get().setUserName(userName);
            order.get().setStatus(OrderStatus.updated);
            repository.save(order.get());
            System.out.println(userName+"! Your Order updated!");
        }else{
            System.out.println("Order not found");
        }
    }
    public Order getOrderById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Order with id: " + id + " do not found"));
    }
    public List<Order> getAllOrders(){
        List<Order> orders = repository.findAll();
        if(orders.isEmpty()){
            return Collections.emptyList();
        }else{
            System.out.println("All orders: "+orders);
            return orders;
        }
    }
    public void deletedOrderById(Long id){
       if(repository.existsById(id)){
           repository.deleteById(id);
           System.out.println("Orders deleted");
       }else{
           System.out.println("Orders not fount");
       }
    }
}
