package com.saga.orderservice.service;

import com.saga.commondtos.dto.OrderRequest;
import com.saga.commondtos.type.OrderStatus;
import com.saga.orderservice.entity.PurchaseOrder;
import com.saga.orderservice.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    private final OrderStatusPublisher orderStatusPublisher;

    @Override
    @Transactional
    public PurchaseOrder createOrder(OrderRequest orderRequest) {
        PurchaseOrder order= orderRepository.save(mapper(orderRequest));
        orderRequest.setOrderId(order.getId());
        //produce kafka event with status orderCreated
        orderStatusPublisher.publishOrderEvent(orderRequest,OrderStatus.ORDER_CREATED);
        return order;
    }

    @Override
    public List<PurchaseOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    private PurchaseOrder mapper(OrderRequest orderRequest) {
      return  PurchaseOrder.builder()
                .productId(orderRequest.getProductId())
                .userId(orderRequest.getUserId())
                .orderStatus(OrderStatus.ORDER_CREATED)
                .price(orderRequest.getAmount())
                .build();

    }


}
