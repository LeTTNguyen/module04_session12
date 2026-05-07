package com.ra.service;

import com.ra.model.dto.request.OrderRequest;
import com.ra.model.entity.Order;
import com.ra.model.entity.OrderStatus;

import java.util.List;

public interface OrderService {
    Order createOrder(OrderRequest orderRequest, String username);
    List<Order> getMyOrders(String username);
    List<Order> getAllOrders();
    Order updateStatus(Long orderId, OrderStatus status);

}
