package com.ra.service;

import com.ra.exception.ProductNotFoundException;
import com.ra.exception.UserNotFoundException;
import com.ra.model.dto.request.OrderItemRequest;
import com.ra.model.dto.request.OrderRequest;
import com.ra.model.entity.*;
import com.ra.repository.OrderRepository;
import com.ra.repository.ProductRepository;
import com.ra.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Override
    public Order createOrder(OrderRequest orderRequest, String username) {
        User user = userRepository.findByEmail(username).orElseThrow(()->new UserNotFoundException("User not found"));
        Order order = new Order();
        order.setUser(user);
        order.setCreatedDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);
        List<OrderItem>  orderItems = new ArrayList<>();
        double total = 0;
        for(OrderItemRequest itemRequest: orderRequest.getOrderItems()){
            Product product = productRepository.findById(itemRequest.getProductId()).orElseThrow(()-> new ProductNotFoundException(itemRequest.getProductId()));
            OrderItem  orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setOrder(order);
            orderItem.setPriceBuy(product.getPrice());
            total +=product.getPrice()*orderItem.getQuantity();
            orderItems.add(orderItem);
        }
        order.setOrderItems(orderItems);
        order.setTotalMoney(total);
        return orderRepository.save(order);
    }

    @Override
    public List<Order> getMyOrders(String username) {
        User user = userRepository.findByEmail(username).orElseThrow(()->new UserNotFoundException("User not found"));
        return orderRepository.findByUser(user);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order updateStatus(Long orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId).orElseThrow(()-> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }
}
