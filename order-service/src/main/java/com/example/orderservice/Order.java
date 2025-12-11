package com.example.orderservice;

import lombok.Data;

@Data
public class Order {

    private Long id;
    private Long productId;
    private Double price;
}
