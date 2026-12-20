package com.basics.springai;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class OrderTool {

    private final Map<String, String>orders = Map.of("O-1001","Wireless Headphones, $129.95, SHIPPED, Not delivered",
            "O-1002", "HP Victus 15inche, $1200.50, NOT SHIIPED, Not delivered");

    @Tool(description = "Lookup for an Order by it ID, for example O- 1546. Return the product, price and Status")

    public String lookupOrder(@ToolParam(description = "The Order ID, for example O-4619") String orderId)
    {
        return orders.getOrDefault(orderId.trim().toUpperCase(), "No order with OrderID" + orderId);
    }
}
