package com.saga.commondtos.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequest {

    private Integer orderId;
    private Integer userId;
    private Integer amount;
}
