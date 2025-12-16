package com.saga.commondtos.event;

import com.saga.commondtos.dto.OrderRequest;
import com.saga.commondtos.type.OrderStatus;
import lombok.*;

import java.util.Date;
import java.util.UUID;


@Data
@Getter
@Setter
@NoArgsConstructor
public class OrderEvent implements Event {

    private final UUID eventId= UUID.randomUUID();
    private final Date eventDate= new Date();
    private OrderRequest orderRequest;
    private OrderStatus orderStatus;

    public OrderEvent(OrderRequest orderRequest, OrderStatus orderStatus) {
        this.orderRequest = orderRequest;
        this.orderStatus = orderStatus;
    }

    @Override
    public UUID getEventId() {
        return eventId;
    }

    @Override
    public Date getDate() {
        return eventDate;
    }


}
