package com.example.demo.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nameUa;
    private String nameEn;
    private Double price;
    private String category;

    public Product(String nameUa, String nameEn, Double price, String category) {
        this.nameUa = nameUa;
        this.nameEn = nameEn;
        this.price = price;
        this.category = category;
    }
}