package com.saga.orderservice.service;


import com.saga.commondtos.dto.OrderRequest;
import com.saga.orderservice.entity.PurchaseOrder;

import java.util.List;

public interface OrderService {
 public PurchaseOrder createOrder(OrderRequest orderRequest);
 public List<PurchaseOrder> getAllOrders();
}
