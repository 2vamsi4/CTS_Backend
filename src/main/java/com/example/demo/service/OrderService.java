package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.OrderProductRequest;
import com.example.demo.dto.OrderRequest;
import com.example.demo.entity.Address;
import com.example.demo.entity.Order;
import com.example.demo.entity.OrderItem;
import com.example.demo.entity.OrderStatus;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.repo.AddressRepository;
import com.example.demo.repo.OrderRepository;
import com.example.demo.repo.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private AddressRepository addressRepository;

    // ---------------- PLACE ORDER ----------------
    @Transactional
    public Order placeOrder(User user, OrderRequest request) {

        Address address = addressRepository.findById(request.getAddressId())
                .orElseThrow(() -> new RuntimeException("Address not found"));

        Order order = new Order();
        order.setUser(user);
        order.setAddress(address);
        order.setStatus(OrderStatus.PLACED);
        order.setCreatedAt(LocalDateTime.now());

        double total = 0;
        List<OrderItem> items = new ArrayList<>();

        for (OrderProductRequest p : request.getProducts()) {

            Product product = productRepository.findById(p.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(p.getQuantity());
            item.setPrice(product.getPrice() * p.getQuantity());
            item.setOrder(order);

            total += item.getPrice();
            items.add(item);
        }

        order.setTotalAmount(total);
        order.setItems(items);

        return orderRepository.save(order);
    }

    // ---------------- USER ORDERS ----------------
    public List<Order> getUserOrders(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    // ---------------- ADMIN: ALL ORDERS ----------------
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // ---------------- UPDATE STATUS ----------------
    public Order updateStatus(Long orderId, OrderStatus status) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);
        return orderRepository.save(order);
    }
}
