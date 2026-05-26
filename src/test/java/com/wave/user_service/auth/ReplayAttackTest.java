package com.wave.user_service.auth;

import org.junit.jupiter.api.Test;

import com.wave.user_service.exceptions.ReplayAttackException;
import com.wave.user_service.helpers.TestData;
import com.wave.user_service.helpers.fakes.repositories.FakeChallengeRepository;
import com.wave.user_service.helpers.fakes.repositories.FakeUserRepository;
import com.wave.user_service.helpers.fakes.services.FakeJwtService;
import com.wave.user_service.helpers.fakes.services.FakeWebAuthnService;
import com.wave.user_service.service.AuthService;
import com.wave.user_service.service.ChallengeService;
import com.wave.user_service.service.UserService;

import reactor.test.StepVerifier;

public class ReplayAttackTest {
    private final AuthService authService = new AuthService(
        new FakeWebAuthnService(),
        new FakeJwtService(),
        new ChallengeService(new FakeChallengeRepository()),
        new UserService(new FakeUserRepository())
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
