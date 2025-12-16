package com.saga.orderservice.service;

import com.saga.commondtos.dto.OrderRequest;
import com.saga.commondtos.type.OrderStatus;

public interface OrderStatusPublisher {

    public void publishOrderEvent(OrderRequest orderRequest, OrderStatus orderStatus);
}
