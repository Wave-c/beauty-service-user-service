package com.wave.user_service.service;

import org.springframework.stereotype.Service;

import com.wave.user_service.repositories.contacts.ChallengeRepository;
import com.webauthn4j.data.client.challenge.Challenge;
import com.webauthn4j.data.client.challenge.DefaultChallenge;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ChallengeService {
    private final ChallengeRepository challengeRepository;

    public Mono<Challenge> generateChallenge() {
        Challenge challenge = new DefaultChallenge();

        return challengeRepository.store(challenge.getValue())
            .thenReturn(challenge);
    }

    public Mono<Boolean> exists(Challenge challenge) {
        return challengeRepository.exists(challenge.getValue());
    }

    public Mono<Boolean> consume(Challenge challenge) {
        return challengeRepository.exists(challenge.getValue())
            .flatMap(exists -> {
                if (exists) {
                    return challengeRepository.delete(challenge.getValue())
                        .thenReturn(true);
                } else {
                    return Mono.just(false);
                }
            });
    }

}
