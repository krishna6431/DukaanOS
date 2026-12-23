package com.dukaanos.health;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Map;
import org.junit.jupiter.api.Test;

class HealthControllerTest {

    @Test
    void healthReportsServiceAsUp() {
        Map<String, String> response = new HealthController().health();

        assertEquals("UP", response.get("status"));
        assertEquals("dukaanos-backend", response.get("service"));
        assertFalse(response.get("timestamp").isBlank());
    }
}
