package org.example.spbootpr1.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
        name = "orders",
        indexes = {
                @Index(name = "inx_orders_customer", columnList = "customer_id"),
                @Index(name = "inx_orders_created", columnList = "created_at DESC")
        })
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @OneToMany(
            mappedBy = "order",
            cascade = {CascadeType.PERSIST, CascadeType.REMOVE},
            orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();




    public Order(String name) { this.name = name; }

    public Order(String name, Customer customer) {
        this.name = name;
        this.customer = customer;
    }


    public void addItem(OrderItem item){ orderItems.add(item); item.setOrder(this);}
    public void removeItem(OrderItem item){orderItems.remove(item); item.setOrder(null);}
}
