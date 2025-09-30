package org.example.spbootpr1.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cutomers", indexes = {
        @Index(name = "inx_customers_email", columnList = "email", unique = true)})
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @Column(nullable = false, unique = true, updatable = false)  // 7-qoida: equals/hashCode uchun barqaror key
    private String email;

    @Embedded
    private Adress adress;

    // 3-qoida: LAZY; 6-qoida: helper metodlar; 4-qoida: PERSIST/REMOVE; 5-qoida: orphanRemoval
    @OneToMany(mappedBy = "customer",
            cascade = {CascadeType.PERSIST, CascadeType.REMOVE},
            orphanRemoval = true,
            fetch = FetchType.LAZY)
    private List<Order> orders = new ArrayList<>();


    public Customer(String name, List<Order> orders) {
        this.name = name;
        this.orders = orders;
    }

    public Customer(String name) {
        this.name = name;
    }


    public void addOrder(Order o) {
        orders.add(o);
        o.setCustomer(this);
    }


    public void removeOrder(Order o) {
        orders.remove(o);
        o.setCustomer(null);
    }

    // 7-qoida: equals/hashCode – natural key (email) bo‘yicha
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        return email != null && email.equals(((Customer) o).email);
    }

    @Override
    public int hashCode() {
        return email != null ? email.hashCode() : 0;
    }
}

