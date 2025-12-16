package com.saga.orderservice.entity;

import com.saga.commondtos.type.OrderStatus;
import com.saga.commondtos.type.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="PURCHASE_ORD")
@Data
@AllArgsConstructor
@RequiredArgsConstructor
@Builder
public class PurchaseOrder {
    @Id
    @GeneratedValue
    private Integer id;
    private Integer userId;
    private Integer productId;
    private Integer price;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;
}
