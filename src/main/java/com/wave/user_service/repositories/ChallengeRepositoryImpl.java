package com.wave.user_service.repositories;

import java.time.Duration;

import org.springframework.data.redis.core.ReactiveRedisOperations;
import org.springframework.stereotype.Repository;

import com.wave.user_service.repositories.contacts.ChallengeRepository;

import reactor.core.publisher.Mono;

@Repository
public class ChallengeRepositoryImpl implements ChallengeRepository {
    private final ReactiveRedisOperations<String, String> challengeStorageOperations;

    public ChallengeRepositoryImpl(ReactiveRedisOperations<String, String> challengeStorageOperations) {
        this.challengeStorageOperations = challengeStorageOperations;
    }

    public Mono<Void> store(byte[] challenge) {
        return challengeStorageOperations.opsForValue()
            .set(challenge.toString(), null, Duration.ofMinutes(5))
            .then();
    }

    public Mono<Boolean> exists(byte[] challenge) {
        return challengeStorageOperations.opsForValue()
            .get(challenge.toString())
            .map(value -> value != null);
    }

    public Mono<Void> delete(byte[] challenge) {
        return challengeStorageOperations.opsForValue()
            .delete(challenge.toString())
            .then();
    }
}
