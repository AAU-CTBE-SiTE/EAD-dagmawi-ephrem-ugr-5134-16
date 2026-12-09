package com.lab.ai_service.client;

import com.lab.ai_service.dto.OrderFact;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class OrderClient {

    private final RestClient restClient;

    public OrderClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://order-service")
                .build();
    }

    public List<OrderFact> getAllOrders() {

        return restClient.get()
                .uri("/api/orders")
                .retrieve()
                .body(new ParameterizedTypeReference<List<OrderFact>>() {});
    }
}