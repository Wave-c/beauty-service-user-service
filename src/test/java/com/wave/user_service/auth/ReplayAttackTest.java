package com.wave.user_service.auth;

import org.junit.jupiter.api.Test;

import com.wave.user_service.exceptions.ReplayAttackException;
import com.wave.user_service.helpers.TestData;
import com.wave.user_service.helpers.fakes.FakeJwtService;
import com.wave.user_service.helpers.fakes.FakeWebAuthnService;
import com.wave.user_service.service.AuthService;

import reactor.test.StepVerifier;

public class ReplayAttackTest {
    private final AuthService authService = new AuthService(
        new FakeWebAuthnService(),
        new FakeJwtService()
    );

    @Test
    void shouldRejectReusedAssertion() {

        var request = TestData.validRequest();

        StepVerifier.create(
            authService.finishAuthentication(request)
        )
        .expectNextCount(1)
        .verifyComplete();

        StepVerifier.create(
            authService.finishAuthentication(request)
        )
        .expectError(ReplayAttackException.class)
        .verify();
    }
}
