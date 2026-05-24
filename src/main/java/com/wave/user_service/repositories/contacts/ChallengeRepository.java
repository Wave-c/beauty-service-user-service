package com.wave.user_service.repositories.contacts;

import reactor.core.publisher.Mono;

public interface ChallengeRepository {
    Mono<Void> store(byte[] challenge);
    Mono<Boolean> exists(byte[] challenge);
    Mono<Void> delete(byte[] challenge);
}
