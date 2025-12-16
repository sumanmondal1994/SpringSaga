package com.saga.orderservice.controller;

import com.saga.commondtos.dto.OrderRequest;
import com.saga.orderservice.entity.PurchaseOrder;
import com.saga.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    @PostMapping("/create")
    public PurchaseOrder createOrder(@RequestBody  OrderRequest orderRequest){
        return orderService.createOrder(orderRequest);
    }

    @GetMapping
    public List<PurchaseOrder> getOrder(){
        return orderService.getAllOrders();
    }
}
