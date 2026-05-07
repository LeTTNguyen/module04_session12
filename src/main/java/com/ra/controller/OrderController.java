package com.ra.controller;

import com.ra.model.dto.request.OrderRequest;
import com.ra.model.dto.request.UpdateOrderStatusRequest;
import com.ra.model.dto.response.ApiResponse;
import com.ra.model.entity.Order;
import com.ra.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("hasAnyRole('CUSTOMER')")
    public ResponseEntity<?> create(@RequestBody OrderRequest orderRequest, Authentication authentication){
        Order order = orderService.createOrder(orderRequest, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(order,"Created successfully",HttpStatus.OK.value()));
    }

    @GetMapping("/my")
    @PreAuthorize("hasAnyRole('CUSTOMER')")
    public ResponseEntity<?> getMyOrders(Authentication authentication){
        List<Order> orders = orderService.getMyOrders(authentication.getName());
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(orders,"My orders",HttpStatus.OK.value()));
    }
    @GetMapping
    @PreAuthorize("hasAnyRole('STAFF','ADMIN')")
    public ResponseEntity<?> getAllOrders(){
        List<Order> orders = orderService.getAllOrders();
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(orders,"Orders",HttpStatus.OK.value()));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('STAFF')")
    public ResponseEntity<?> updateOrderStatus(@PathVariable Long id, @RequestBody UpdateOrderStatusRequest request){
        Order order = orderService.updateStatus(id,request.getStatus());
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(order,"Updated successfully",HttpStatus.OK.value()));
    }
}
