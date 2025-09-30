package org.example.spbootpr1.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor

@Embeddable
public class Adress {

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String street;

}
