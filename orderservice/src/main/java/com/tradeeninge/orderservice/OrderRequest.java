package com.tradeeninge.orderservice;


import lombok.Data;

@Data
public class OrderRequest {
    private  Long userId;
    private  String symbol;
    private int quantity;
    private String type; // "buy" or "sell"
}
