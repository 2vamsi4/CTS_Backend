package com.example.demo.dto;

import lombok.Data;

@Data
public class OrderProductRequest {
    private Long productId;
    private int quantity;
}

