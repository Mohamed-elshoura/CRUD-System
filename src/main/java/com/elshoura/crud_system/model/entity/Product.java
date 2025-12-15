package com.elshoura.crud_system.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "product_name", nullable = false, unique = true)
    private String productName;
    @Column( nullable = false, unique = false)
    private String description;
    @Column(name = "expiration_date", nullable = false, unique = false)
    private LocalDate expirationDate ;
    @Column(name = "product_image", nullable = false, unique = false)
    private String productImage ;
    @Column( nullable = false, unique = false)
    private String manufacturer;
    @Column(precision = 10, scale = 2, nullable = false, unique = false)
    private BigDecimal price;
    @Column( nullable = false, unique = false)
    private String availability;
}
