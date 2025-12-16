package com.saga.orderservice.config;


import com.saga.commondtos.dto.OrderRequest;
import com.saga.commondtos.type.OrderStatus;
import com.saga.commondtos.type.PaymentStatus;
import com.saga.orderservice.entity.PurchaseOrder;
import com.saga.orderservice.repository.OrderRepository;
import com.saga.orderservice.service.OrderStatusPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;

import java.util.function.Consumer;

@Configuration
@RequiredArgsConstructor
public class OrderStatusHandler
{
    private final OrderRepository orderRepository;
    private final OrderStatusPublisher orderStatusPublisher;

    @Transactional
    public void  updateOrder(int id, Consumer<PurchaseOrder> consumer){
         orderRepository.findById(id)
                .ifPresent(consumer.andThen(this::updateOrder));
    }

    private void updateOrder(PurchaseOrder purchaseOrder) {
        boolean ispaymentComplete=  PaymentStatus.PAYMENT_COMPLETED.equals(purchaseOrder.getPaymentStatus());
       OrderStatus orderStatus= ispaymentComplete? OrderStatus.ORDER_COMPLETED:OrderStatus.ORDER_CANCELED;
       purchaseOrder.setOrderStatus(orderStatus);
       if(!ispaymentComplete){
           orderStatusPublisher.publishOrderEvent(convertEntity(purchaseOrder),orderStatus);
       }
    }

    public OrderRequest convertEntity(PurchaseOrder purchaseOrder){
          return  OrderRequest.builder()
                    .orderId(purchaseOrder.getId())
                    .userId(purchaseOrder.getUserId())
                    .amount(purchaseOrder.getPrice())
                     .productId(purchaseOrder.getProductId())
                    .build();

    }
}
