package com.saga.orderservice.service;

import com.saga.commondtos.dto.OrderRequest;
import com.saga.commondtos.event.OrderEvent;
import com.saga.commondtos.type.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Sinks;

@Service
@RequiredArgsConstructor
public class OrderStatusPublisherImpl implements  OrderStatusPublisher {

    private final Sinks.Many<OrderEvent> orderSinks;
    public void publishOrderEvent(OrderRequest orderRequest, OrderStatus orderStatus) {

        OrderEvent orderEvent = new OrderEvent(orderRequest, orderStatus);
       orderSinks.tryEmitNext(orderEvent);
    }
}
