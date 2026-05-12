package com.stt.marketshoptesttask.service;

import com.stt.marketshoptesttask.entity.Order;
import com.stt.marketshoptesttask.entity.OrderItem;
import com.stt.marketshoptesttask.entity.Product;
import com.stt.marketshoptesttask.repository.OrderItemsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderItemService {
    private final OrderItemsRepository repository;

    public Long createOrderItem(Product product, Order order, int quantity){
        System.out.println("Creating order item...");
        OrderItem orderItem = new OrderItem();
        orderItem.setProduct(product);
        orderItem.setOrder(order);
        orderItem.setQuantity(quantity);
        return repository.save(orderItem).getId();
    }
    public void updateOrderItem(Long id, int quantity,Product product){
        System.out.println("Updating order item...");
        Optional<OrderItem> orderItem = repository.findById(id);
        if(orderItem.isPresent()){
            orderItem.get().setProduct(product);
            orderItem.get().setQuantity(quantity);
            repository.save(orderItem.get());
        }else{
            System.out.println("OrderItem not found");
        }
    }
    public void showPopularProducts(){
        List<Object[]> stats = repository.findMostPopularProducts();
        for(Object[] row : stats){
            Product product = (Product) row[0];
            Long totalQuantity = (Long) row[1];
            System.out.println(product.getName()+" : "+totalQuantity);
        }
    }
}
