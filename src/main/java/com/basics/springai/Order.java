package com.basics.springai;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class Order {
    private static final Logger log = LoggerFactory.getLogger(Order.class);
    private static final String INSTRUCTION = """
            You are a helpful assistant, Be polite to even rude customers. Keep answers short and never guess. And if they need any assistance they should contact this support number 0544686843
            """;
    private final ChatClient chatClient;
    private final OrderTool orderTool;

    public Order(ChatClient.Builder chatClientBuilder, OrderTool orderTool) {
        this.chatClient = chatClientBuilder.defaultSystem(INSTRUCTION).build();
        this.orderTool = orderTool;
    }

    public String answer(String question){
        log.info("[Order] working on: {}", question);
        return chatClient.prompt()
                .user(question)
                .tools(orderTool)
                .call()
                .content();
    }
}
