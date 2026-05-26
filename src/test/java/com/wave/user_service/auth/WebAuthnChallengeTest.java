package com.wave.user_service.auth;

import org.junit.jupiter.api.Test;

import com.wave.user_service.helpers.TestData;
import com.wave.user_service.helpers.fakes.repositories.FakeChallengeRepository;
import com.wave.user_service.service.ChallengeService;
import com.webauthn4j.data.client.challenge.Challenge;

import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

public class WebAuthnChallengeTest {
    private final ChallengeService challengeService = new ChallengeService(new FakeChallengeRepository());

    @Test
    void shouldGenerateUniqueChallenge() {
        Mono<Challenge> first = challengeService.generateChallenge(TestData.validUserId());
        Mono<Challenge> second = challengeService.generateChallenge(TestData.validUserId());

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
                challengeService.generateChallenge(TestData.validUserId());

        StepVerifier.create(
            challengeMono.flatMap(challenge ->
                challengeService.exists(challenge, TestData.validUserId())
            ))
        .expectNext(true)
        .verifyComplete();
    }

    @Test
    void shouldInvalidateChallengeAfterUsage() {

        Mono<Challenge> challengeMono =
            challengeService.generateChallenge(TestData.validUserId());

        StepVerifier.create(
            challengeMono.flatMap(challenge ->
                challengeService.consume(challenge, TestData.validUserId())
            ))
        .expectNext(true)
        .verifyComplete();

        StepVerifier.create(
            challengeMono.flatMap(challenge ->
                challengeService.exists(challenge, TestData.validUserId())
            ))
        .expectNext(false)
        .verifyComplete();
    }
}
