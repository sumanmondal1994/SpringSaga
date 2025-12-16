package com.saga.paymentservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table
@RequiredArgsConstructor
@Data
@Getter
@Setter
@AllArgsConstructor
public class UserBalance {

    @Id
    private int userId;
    private int price;
}
