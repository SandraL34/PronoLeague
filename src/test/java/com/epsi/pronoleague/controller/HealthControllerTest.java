package com.epsi.pronoleague.controller;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class HealthControllerTest {

    private final HealthController controller =
            new HealthController();

    @Test
    void shouldReturnOkStatus() {

        ResponseEntity<?> response =
                ResponseEntity.ok(controller.health());

        assertEquals(
                HttpStatus.OK,
                response.getStatusCode()
        );

        assertEquals(
                "ok",
                controller.health().get("status")
        );
    }
}