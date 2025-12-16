package com.saga.paymentservice.service;

import com.saga.commondtos.dto.OrderRequest;
import com.saga.commondtos.dto.PaymentRequest;
import com.saga.commondtos.event.OrderEvent;
import com.saga.commondtos.event.PaymentEvent;
import com.saga.commondtos.type.PaymentStatus;
import com.saga.paymentservice.entity.UserBalance;
import com.saga.paymentservice.entity.UserTransaction;
import com.saga.paymentservice.repository.UserBalanceRepository;
import com.saga.paymentservice.repository.UserTransactionRepository;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final UserBalanceRepository userBalanceRepository;
    private final UserTransactionRepository userTransactionRepository;


    @PostConstruct
    public void initUserBalanceInDB(){
        userBalanceRepository.saveAll(Stream.of(new UserBalance(100,500),
                new UserBalance(101,2000),
                new UserBalance(102,1500),
                new UserBalance(103,2500),
                new UserBalance(104,3500),
                new UserBalance(105,4500)).collect(Collectors.toList()));
    }

    @Override
    @Transactional
    public PaymentEvent newOrderEvent(OrderEvent orderEvent) {
            OrderRequest orderRequest = orderEvent.getOrderRequest();
        PaymentRequest paymemtReq= PaymentRequest.builder()
                .orderId(orderRequest.getOrderId())
                .userId(orderRequest.getUserId())
                .amount(orderRequest.getAmount())
                .build();

       return userBalanceRepository.findById(orderRequest.getUserId())
                .filter(userBalance -> userBalance.getPrice()>orderRequest.getAmount())
                .map(userBalance -> {
                    userBalance.setPrice(userBalance.getPrice() - orderRequest.getAmount());
                    userTransactionRepository.save( new UserTransaction(orderRequest.getOrderId(), orderRequest.getUserId(), orderRequest.getAmount()));
                    return new PaymentEvent(paymemtReq, PaymentStatus.PAYMENT_SUCCESS);
                }).orElse(new PaymentEvent(paymemtReq, PaymentStatus.PAYMENT_FAILED));
    }

    @Override
    public void cancelOrderEvent(OrderEvent orderEvent) {
        userTransactionRepository.findById(orderEvent.getOrderRequest().getOrderId())
                .ifPresent(userTransaction -> {
                    userTransactionRepository.delete(userTransaction);
                    userTransactionRepository.findById(userTransaction.getUserId())
                            .ifPresent(userBalance-> userBalance.setAmount(userBalance.getAmount()+ userTransaction.getAmount()));
                });
    }
}
