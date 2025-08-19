package com.example.demo.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingServiceTest {
    @Test
    void testGreeting() {
        GreetingService service = new GreetingService();
        assertEquals("Hello, Spring Boot with Maven!", service.getGreeting());
    }
}
