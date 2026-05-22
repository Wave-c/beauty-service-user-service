package com.wave.user_service.auth;

import org.junit.jupiter.api.Test;

import com.wave.user_service.service.ChallengeService;
import com.webauthn4j.data.client.challenge.Challenge;

import reactor.test.StepVerifier;

public class WebAuthnChallengeTest {
    private final ChallengeService challengeService = new ChallengeService();

    @Test
    void shouldGenerateUniqueChallenge() {
        Challenge first = challengeService.generateChallenge();
        Challenge second = challengeService.generateChallenge();

        assert !first.equals(second);
    }

    @Test
    void shouldStoreChallenge() {

        Challenge challenge =
                challengeService.generateChallenge();

        StepVerifier.create(
                        challengeService.exists(challenge)
                )
                .expectNext(true)
                .verifyComplete();
    }

    @Test
    void shouldInvalidateChallengeAfterUsage() {

        Challenge challenge =
            challengeService.generateChallenge();

        StepVerifier.create(
            challengeService.consume(challenge)
        )
        .expectNext(true)
        .verifyComplete();

        StepVerifier.create(
            challengeService.exists(challenge)
        )
        .expectNext(false)
        .verifyComplete();
    }
}
