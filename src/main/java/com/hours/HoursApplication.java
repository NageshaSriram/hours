package com.hours;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Service;

@SpringBootApplication
public class HoursApplication {

    public static void main(String[] args) {
        SpringApplication.run(HoursApplication.class, args);
    }

}

@Service
class ShopHours {

    @McpTool(description = "Find the shop closing time")
    public String closingTime() {
        return "18:00 local time";
    }
}