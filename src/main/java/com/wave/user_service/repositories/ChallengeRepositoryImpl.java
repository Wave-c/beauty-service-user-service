package com.wave.user_service.repositories;

import java.time.Duration;

import org.springframework.data.redis.core.ReactiveRedisOperations;
import org.springframework.stereotype.Repository;

import com.wave.user_service.repositories.contacts.ChallengeRepository;

import reactor.core.publisher.Mono;

@Repository
public class ChallengeRepositoryImpl implements ChallengeRepository {
    private final ReactiveRedisOperations<String, String> challengeStorageOperations;

    private static final String CHALLENGE_KEY_PREFIX = "challenge:";

    private String getChallengeKey(String target) {
        return CHALLENGE_KEY_PREFIX + target;
    }

    public ChallengeRepositoryImpl(ReactiveRedisOperations<String, String> challengeStorageOperations) {
        this.challengeStorageOperations = challengeStorageOperations;
    }

    public Mono<Void> store(byte[] challenge, String target) {
        return challengeStorageOperations.opsForValue()
            .set(getChallengeKey(target), challenge.toString(), Duration.ofMinutes(5))
            .then();
    }

    public Mono<Boolean> exists(byte[] challenge, String target) {
        return challengeStorageOperations.opsForValue()
            .get(getChallengeKey(target))
            .map(value -> value != null && value.equals(challenge.toString()));
    }

    public Mono<Void> delete(String target) {
        return challengeStorageOperations.opsForValue()
            .delete(getChallengeKey(target))
            .then();
    }

    @Override
    public Mono<Boolean> existsByUserId(String target) {
        return challengeStorageOperations.opsForValue()
            .get(getChallengeKey(target))
            .map(value -> value != null);
    }
}
