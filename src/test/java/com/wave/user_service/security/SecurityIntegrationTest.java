package com.wave.user_service.security;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment =
        SpringBootTest.WebEnvironment.RANDOM_PORT)
class SecurityIntegrationTest {

    @Autowired
    WebTestClient webTestClient;

    @Test
    @DisplayName("""
        should deny access
        without jwt
    """)
    void shouldDenyWithoutJwt() {

        webTestClient.get()
            .uri("/api/profile")
            .exchange()
            .expectStatus()
            .isUnauthorized();
    }

    @Test
    @DisplayName("""
        should allow access
        with valid jwt
    """)
    void shouldAllowWithValidJwt() {

        webTestClient.get()
            .uri("/api/profile")
            .cookie("access_token", "valid-jwt")
            .exchange()
            .expectStatus()
            .isOk();
    }
}