package com.lab.ai_service.service;

import com.lab.ai_service.client.OrderClient;
import com.lab.ai_service.dto.OrderFact;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AiService {

    private final OrderClient orderClient;
    private final ChatClient chatClient;

    public AiService(
            OrderClient orderClient,
            ChatClient.Builder chatClientBuilder) {

        this.orderClient = orderClient;
        this.chatClient = chatClientBuilder.build();
    }

    public String askQuestion(String question) {

        // 1. Retrieve real order data
        List<OrderFact> orders = orderClient.getAllOrders();

        if (orders == null || orders.isEmpty()) {
            return "There are currently no orders in the system.";
        }

        // 2. Convert the orders into readable facts
        String orderData = orders.stream()
                .map(order ->
                        "Order ID: " + order.id()
                                + ", Customer ID: " + order.customerId()
                                + ", Product: " + order.productName()
                                + ", Quantity: " + order.quantity()
                                + ", Total Amount: " + order.totalAmount()
                )
                .collect(Collectors.joining("\n"));

        // 3. Give the question and actual facts to the AI
        return chatClient.prompt()
                .system("""
                        You are an assistant for an order management system.

                        Answer questions using ONLY the order information
                        provided by the application.

                        Do not invent customers, products, quantities,
                        order IDs, or amounts.

                        If the supplied information does not contain
                        the answer, clearly say that the information
                        could not be found in the available orders.

                        Be clear and concise.
                        """)
                .user("""
                        User question:
                        %s

                        Available order information:
                        %s
                        """.formatted(question, orderData))
                .call()
                .content();
    }
}