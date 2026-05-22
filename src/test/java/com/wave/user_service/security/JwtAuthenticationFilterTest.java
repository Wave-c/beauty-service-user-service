package com.wave.user_service.security;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpCookie;
import org.springframework.mock.http.server.reactive.MockServerHttpRequest;
import org.springframework.mock.web.server.MockServerWebExchange;
import org.springframework.web.server.ServerWebExchange;

import com.wave.user_service.components.filters.JwtAuthenticationFilter;
import com.wave.user_service.exceptions.InvalidJwtException;

import reactor.test.StepVerifier;

class JwtAuthenticationFilterTest {

    private final JwtAuthenticationFilter filter =
        new JwtAuthenticationFilter();

    @Test
    @DisplayName("""
        should authenticate request
        when jwt valid
    """)
    void shouldAuthenticateWhenJwtValid() {

        MockServerHttpRequest request =
            MockServerHttpRequest.get("/api/profile")
                .cookie(new HttpCookie("access_token", "valid-jwt"))
                .build();

        ServerWebExchange exchange =
            MockServerWebExchange.from(request);

        StepVerifier.create(
            filter.filter(exchange, null)
        )
        .verifyComplete();
    }

    @Test
    @DisplayName("""
        should reject request
        when jwt invalid
    """)
    void shouldRejectWhenJwtInvalid() {

        MockServerHttpRequest request =
            MockServerHttpRequest.get("/api/profile")
                .cookie(new HttpCookie("access_token", "invalid-jwt"))
                .build();

        ServerWebExchange exchange =
            MockServerWebExchange.from(request);

        StepVerifier.create(
            filter.filter(exchange, null)
        )
        .expectError(InvalidJwtException.class)
        .verify();
    }
}
