package com.wave.user_service.auth;

import org.junit.jupiter.api.Test;

import com.wave.user_service.helpers.fakes.FakeChallengeRepository;
import com.wave.user_service.service.ChallengeService;
import com.webauthn4j.data.client.challenge.Challenge;

import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

public class WebAuthnChallengeTest {
    private final ChallengeService challengeService = new ChallengeService(new FakeChallengeRepository());

    @Test
    void shouldGenerateUniqueChallenge() {
        Mono<Challenge> first = challengeService.generateChallenge();
        Mono<Challenge> second = challengeService.generateChallenge();

        StepVerifier.create(
            Mono.zip(first, second)
                .map(tuple -> !tuple.getT1().equals(tuple.getT2()))
        )
        .expectNext(true)
        .verifyComplete();
    }

    @Test
    void shouldStoreChallenge() {

        Mono<Challenge> challengeMono =
                challengeService.generateChallenge();

        StepVerifier.create(
            challengeMono.flatMap(challenge ->
                challengeService.exists(challenge)
            ))
        .expectNext(true)
        .verifyComplete();
    }

    @Test
    void shouldInvalidateChallengeAfterUsage() {

        Mono<Challenge> challengeMono =
            challengeService.generateChallenge();

        StepVerifier.create(
            challengeMono.flatMap(challenge ->
                challengeService.consume(challenge)
            ))
        .expectNext(true)
        .verifyComplete();

        StepVerifier.create(
            challengeMono.flatMap(challenge ->
                challengeService.exists(challenge)
            ))
        .expectNext(false)
        .verifyComplete();
    }
}
