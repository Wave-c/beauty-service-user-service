package com.wave.user_service.auth;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.wave.user_service.dtos.AuthResponse;
import com.wave.user_service.exceptions.InvalidAssertionException;
import com.wave.user_service.helpers.TestData;
import com.wave.user_service.helpers.fakes.FakeJwtService;
import com.wave.user_service.helpers.fakes.FakeWebAuthnService;
import com.wave.user_service.service.AuthService;
import com.wave.user_service.service.contracts.JwtService;
import com.wave.user_service.service.contracts.WebAuthnService;

import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

class AuthServiceTest {

    private final WebAuthnService webAuthnService = new FakeWebAuthnService();

    private final JwtService jwtService = new FakeJwtService();

    private final AuthService authService = new AuthService(
        webAuthnService, jwtService
    );

    @Test
    @DisplayName("""
        should generate jwt
        after successful authentication
    """)
    void shouldGenerateJwtAfterAuthentication() {

        var request = TestData.validRequest();

        Mono<AuthResponse> result =
            authService.finishAuthentication(request);

        StepVerifier.create(result)
            .assertNext(response -> {

                assert response.accessToken() != null;
                assert response.accessToken()
                    .startsWith("jwt-");
            })
            .verifyComplete();
    }

    @Test
    @DisplayName("""
        should fail
        when assertion invalid
    """)
    void shouldFailWhenAssertionInvalid() {

        var request = TestData.invalidRequest();

        StepVerifier.create(
            authService.finishAuthentication(request)
        )
        .expectError(InvalidAssertionException.class)
        .verify();
    }
}