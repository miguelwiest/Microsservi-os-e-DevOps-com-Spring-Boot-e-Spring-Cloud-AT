package com.example.orderservice;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final ProductServiceClient productServiceClient;

    public OrderService(ProductServiceClient productServiceClient) {
        this.productServiceClient = productServiceClient;
    }

    public Order createOrder(Long productId) {
        Product product = productServiceClient.getProductById(productId);
        if (product != null) {
            Order order = new Order();
            order.setProductId(product.getId());
            order.setPrice(product.getPrice());
            // In a real application, we would persist the order here.
            // For this example, we are just returning it.
            return order;
        }
        return null;
    }
}
