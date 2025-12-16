package com.saga.orderservice.config;

import com.saga.commondtos.event.PaymentEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
@RequiredArgsConstructor
public class EventConsumerConfig {

    private final OrderStatusHandler orderStatusHandler;

    @Bean
    public Consumer<PaymentEvent> paymentEventConsumer(){

            return (payment)->  orderStatusHandler.updateOrder(payment.getPaymentRequest().getOrderId(),

                    purchaseOrder -> {
                        purchaseOrder.setPaymentStatus(payment.getPaymentStatus());
                    });
    }
}
