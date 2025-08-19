package com.tradeeninge.orderservice.controller;

import com.tradeeninge.orderservice.OrderRequest;
import com.tradeeninge.orderservice.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService= orderService;
    }

    @PostMapping("/buy")
    public String buy(@RequestBody OrderRequest orderRequest){
        orderRequest.setType("BUY");
        System.out.println("Received order request: " + orderRequest);
        return orderService.processOrder(orderRequest);
    }

    @PostMapping("/sell")
    public String sell(@RequestBody OrderRequest request){
        request.setType("SELL");
        return orderService.processOrder(request);
    }
}
