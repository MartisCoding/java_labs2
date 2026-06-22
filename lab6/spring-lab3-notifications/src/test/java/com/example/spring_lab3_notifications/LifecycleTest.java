package com.example.spring_lab3_notifications;

import org.aspectj.lang.annotation.After;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LifecycleTest {
    @BeforeEach
    void setUp() {
        System.out.println("Setting up test environment");
    }

    @AfterEach
    void tearDown() {
        System.out.println("Tearing down test environment");
    }

    @Test
    void firstTest() {
        System.out.println("Running firstTest");
    }

    @Test
    void secondTest() {
        System.out.println("Running secondTest");
    }
}
