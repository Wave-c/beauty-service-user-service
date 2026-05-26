package com.wave.user_service.auth;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.wave.user_service.dtos.api.AuthResponse;
import com.wave.user_service.exceptions.InvalidAssertionException;
import com.wave.user_service.helpers.TestData;
import com.wave.user_service.helpers.fakes.repositories.FakeChallengeRepository;
import com.wave.user_service.helpers.fakes.repositories.FakeUserRepository;
import com.wave.user_service.helpers.fakes.services.FakeJwtService;
import com.wave.user_service.helpers.fakes.services.FakeWebAuthnService;
import com.wave.user_service.service.AuthService;
import com.wave.user_service.service.ChallengeService;
import com.wave.user_service.service.UserService;
import com.wave.user_service.service.contracts.JwtService;
import com.wave.user_service.service.contracts.WebAuthnService;

import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

class AuthServiceTest {

    private final WebAuthnService webAuthnService = new FakeWebAuthnService();

    private final JwtService jwtService = new FakeJwtService();

    private final ChallengeService challengeService = new ChallengeService(
        new FakeChallengeRepository()
    );

    private final UserService userService = new UserService(
        new FakeUserRepository()
    );

    private final AuthService authService = new AuthService(
        webAuthnService, jwtService, challengeService, userService
    );

    @Test
    @DisplayName("""
        should generate request options
        with valid parameters
    """)
    void shouldGenerateRequestOptions() {

        StepVerifier.create(
                authService.startAuthentication("alex")
        )
        .assertNext(options -> {

            assertNotNull(options.challenge());

            assertEquals(
                    "localhost",
                    options.rpId()
            );

            assertFalse(
                    options.allowCredentials().isEmpty()
            );
        })
        .verifyComplete();
    }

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