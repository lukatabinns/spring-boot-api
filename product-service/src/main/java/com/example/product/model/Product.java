package com.example.product.model;
import jakarta.persistence.*;
import lombok.*;
@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String sku; private String name;
    @Column(length = 2000) private String description;
    private Integer stock; private Double price;
}
