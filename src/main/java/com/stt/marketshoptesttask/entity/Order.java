package com.stt.marketshoptesttask.entity;

import com.stt.marketshoptesttask.status.OrderStatus;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Setter
@Getter
@EqualsAndHashCode
@ToString
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String userName;
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    public Order(Long id, String userName, OrderStatus status) {
        this.id = id;
        this.userName = userName;
        this.status = status;
    }

    public Order() {
    }
}
