package com.saga.commondtos.event;

import com.saga.commondtos.dto.PaymentRequest;
import com.saga.commondtos.type.PaymentStatus;
import lombok.*;

import java.util.Date;
import java.util.UUID;

@RequiredArgsConstructor
@Data
@Getter
@Setter
@Builder
public class PaymentEvent implements Event {
    private final UUID eventId= UUID.randomUUID();
    private final Date eventDate= new Date();
    private PaymentRequest paymentRequest;
    private PaymentStatus paymentStatus;

    public PaymentEvent(PaymentRequest paymentRequest, PaymentStatus paymentStatus) {
        this.paymentRequest = paymentRequest;
        this.paymentStatus = paymentStatus;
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
