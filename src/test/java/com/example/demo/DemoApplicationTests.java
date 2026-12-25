package com.example.demo;

import com.example.demo.controller.HelloController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(useMainMethod = SpringBootTest.UseMainMethod.ALWAYS)
class DemoApplicationTests {
    @Autowired
    private HelloController controller;

    @Test
    void contextLoads() {
        assertEquals("Hello from Spring Boot!", controller.hello());
    }
}
