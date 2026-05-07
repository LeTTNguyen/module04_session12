package com.ra.model.dto.request;

import com.ra.model.entity.OrderStatus;

public class UpdateOrderStatusRequest {
    private OrderStatus status;

    public OrderStatus getStatus() {
        return status;
    }
}
