package com.example.orderservice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @InjectMocks
    private OrderService orderService;

    @Mock
    private ProductServiceClient productServiceClient;

    @Test
    public void testCreateOrder() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Test Product");
        product.setPrice(10.0);

        when(productServiceClient.getProductById(1L)).thenReturn(product);

        Order order = orderService.createOrder(1L);

        assertNotNull(order);
        assertEquals(1L, order.getProductId());
        assertEquals(10.0, order.getPrice());
    }
}
