package com.wave.user_service.helpers.fakes;

import java.util.Base64;
import java.util.HashSet;
import java.util.Set;

import com.wave.user_service.repositories.contacts.ChallengeRepository;

import reactor.core.publisher.Mono;

public class FakeChallengeRepository implements ChallengeRepository {
    private final Set<String> challenges = new HashSet<>();

    @Override
    public Mono<Void> store(byte[] challenge) {
        challenges.add(Base64.getEncoder().encodeToString(challenge));
        return Mono.empty();
    }

    @Override
    public Mono<Boolean> exists(byte[] challenge) {
        return Mono.just(challenges.contains(Base64.getEncoder().encodeToString(challenge)));
    }

    @Override
    public Mono<Void> delete(byte[] challenge) {
        challenges.remove(Base64.getEncoder().encodeToString(challenge));
        return Mono.empty();
    }
    
}
