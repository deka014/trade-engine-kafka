package com.tradeeninge.orderservice.service;

import com.tradeeninge.orderservice.OrderRequest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private static final String TOPIC = "order-topic";
    private KafkaTemplate<String,String> kafkaTemplate;

    public OrderService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public String processOrder(OrderRequest orderRequest) {
        // Here you would typically validate the order request, check product availability, etc.
        // For simplicity, we are just sending the order request to Kafka.
        System.out.println("Processing order: " + orderRequest);
        kafkaTemplate.send(TOPIC, orderRequest.getUserId().toString(), toJson(orderRequest) );
        System.out.println("Order sent to Kafka topic: " + TOPIC);
        return "Order processed successfully";
    }

    private String toJson(OrderRequest request) {
        return String.format(
                "{\"user_id\":%d,\"symbol\":\"%s\",\"qty\":%d,\"type\":\"%s\"}",
                request.getUserId(), request.getSymbol(), request.getQuantity(), request.getType());
    }
}
