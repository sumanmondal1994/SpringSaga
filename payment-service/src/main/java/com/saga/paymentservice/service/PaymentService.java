package com.saga.paymentservice.service;

import com.saga.commondtos.event.OrderEvent;
import com.saga.commondtos.event.PaymentEvent;

public interface PaymentService {

    PaymentEvent newOrderEvent(OrderEvent orderEvent);

    void cancelOrderEvent(OrderEvent orderEvent);
}
