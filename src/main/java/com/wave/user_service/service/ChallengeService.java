package com.wave.user_service.service;

import java.util.UUID;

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

    public Mono<Challenge> generateChallenge(UUID target) {
        Challenge challenge = new DefaultChallenge();

        return challengeRepository.store(challenge.getValue(), target.toString())
            .thenReturn(challenge);
    }

    public Mono<Boolean> exists(Challenge challenge, UUID target) {
        return challengeRepository.exists(challenge.getValue(), target.toString());
    }

    public Mono<Boolean> consume(Challenge challenge, UUID target) {
        return challengeRepository.exists(challenge.getValue(), target.toString())
            .flatMap(exists -> {
                if (exists) {
                    return challengeRepository.delete(target.toString())
                        .thenReturn(true);
                } else {
                    return Mono.just(false);
                }
            });
    }

}
