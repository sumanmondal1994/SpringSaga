package com.saga.commondtos.dto;


import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequest {
    private Integer userId;
    private Integer productId;
    private Integer amount;
    private Integer orderId;
}
