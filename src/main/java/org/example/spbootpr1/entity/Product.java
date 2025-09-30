package org.example.spbootpr1.entity;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "products", indexes = {
        @Index(name = "inx_products_sku", columnList = "sku", unique = true)})
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, updatable = false)
    private String sku;

    @Column(nullable = false)
    private BigDecimal price;

    private String title;

    @Override
    public int hashCode() {
        return sku != null ? sku.hashCode() : 0;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj == this) return true;
        if(!(obj instanceof Product)) return false;
        return sku != null && sku.equals(((Product) obj).sku);
    }
}
