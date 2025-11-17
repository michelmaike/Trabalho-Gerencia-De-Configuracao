package com.seutrabalho;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {
    @Test
    public void testGetHello() {
        assertEquals("Hello Build!", App.getHello());
    }
}