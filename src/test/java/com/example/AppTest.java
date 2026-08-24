package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests unitaires pour App.
 */
public class AppTest {

    @Test
    public void testMessageIsNotNull() {
        assertNotNull(App.getMessage());
    }

    @Test
    public void testMessageContent() {
        assertEquals("Hello World from Java + Maven!", App.getMessage());
    }
}
