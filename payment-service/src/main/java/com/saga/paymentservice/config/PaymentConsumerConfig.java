package com.saga.paymentservice.config;

import com.saga.commondtos.event.OrderEvent;
import com.saga.commondtos.event.PaymentEvent;
import com.saga.commondtos.type.OrderStatus;
import com.saga.paymentservice.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.reactivestreams.Publisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Flux;
import java.util.function.Function;
import reactor.core.publisher.Mono;

@Configuration
@RequiredArgsConstructor
public class PaymentConsumerConfig {

    private final PaymentService paymentService;

    @Bean
    public Function<Flux<OrderEvent>, Flux<PaymentEvent>> processPayment() {
        return orderEventFlux -> orderEventFlux.flatMap(this::handlePayment);
    }

    private Mono<PaymentEvent> handlePayment(OrderEvent orderEvent) {
        // get the userId and then check the balance availability ,

        if (OrderStatus.ORDER_CREATED.equals(orderEvent.getOrderStatus())) {
            return Mono.fromSupplier(() -> this.paymentService.newOrderEvent(orderEvent));
        } else {
            return Mono.fromRunnable(() -> this.paymentService.cancelOrderEvent(orderEvent));
        }

        // if balance sufficient then payment completed and deduct amount from DB
        // if payment not sufficient then simply cancle the order event and update the
        // amount in DB
    }
}
