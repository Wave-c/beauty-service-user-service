package com.wave.user_service.repositories.contacts;

import reactor.core.publisher.Mono;

public interface ChallengeRepository {
    Mono<Void> store(byte[] challenge, String target);
    Mono<Boolean> exists(byte[] challenge, String target);
    Mono<Void> delete(String target);
    Mono<Boolean> existsByUserId(String target);
}
