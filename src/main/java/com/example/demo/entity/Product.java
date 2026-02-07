package com.example.demo.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double price;
    private double originalPrice;

    private double rating;
    private int reviewsCount;

    private String image;
    private String category;

    private boolean isTopSelling;
    private boolean isTrending;

    @Column(length = 1000)
    private String description;

    @Column(length = 500)
    private String instructions;

    @Column(length = 500)
    private String deliveryInfo;

    @ElementCollection
    private List<String> images;

    @ElementCollection
    private List<String> offers;
}

