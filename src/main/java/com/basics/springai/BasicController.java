package com.basics.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicController {
    private final ChatClient chatClient;
    private final OrderTool orderTools;
    private final OrderAgent orderAgent;
    private final Order order;


    public BasicController(ChatClient.Builder chatClientBuilder, OrderTool orderTools, OrderAgent orderAgent, Order order) {
        this.chatClient = chatClientBuilder.build();
        this.orderTools = orderTools;
        this.orderAgent = orderAgent;
        this.order = order;
    }

    // This is User Prompt we will be covering system prompt later in this code
    @GetMapping("/api/chat")
    public String chat(@RequestParam String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }


    @GetMapping("/api/read")
    public CustomerRequest read(@RequestParam String message){
        return chatClient.prompt()
                .system("You are a helpful assistant, Be polite to even rude customers. Keep answers short and never guess. And if they need any assistance they should contact this support number 0544686843")
                .user(message)
                .tools(orderTools)
                .call()
                .entity(CustomerRequest.class);
    }

    public enum Topic{
        ORDER,
        RETURN,
        PRODUCT,
        OTHER
    }
    public record CustomerRequest(String orderId, Topic topic){

    }

    @GetMapping("/api/agent")
    public String agent(@RequestParam String message){
        return orderAgent.answer(message);
    }

    @GetMapping("/api/order")
    public String order(@RequestParam String message){
        return order.answer(message);
    }

}

