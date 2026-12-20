package com.basics.springai;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class OrderAgent {
    private static final Logger log = LoggerFactory.getLogger(OrderAgent.class);
    private static final String INSTRUCTION = """
            You are the order specialist for an online shop
            You answer question about order status and shipping
            Always use the lookupOder tool to get real order details Never guess answers
            If the customer did not give an order Id, ask for it
            If the message is about anything else, say you can only help with order
            Keep the answer short and Friendly
            
            """;

    private final ChatClient chatClient;
    private final OrderTool orderTool;

    public OrderAgent(ChatClient.Builder chatClientBuilder, OrderTool orderTool) {
        this.chatClient = chatClientBuilder.defaultSystem(INSTRUCTION).build();
        this.orderTool = orderTool;
    }

    public String answer(String question){
        log.info("[OrderAgent] working on: {}", question);
        return chatClient.prompt()
                .user(question)
                .tools(orderTool)
                .call()
                .content();
    }

}