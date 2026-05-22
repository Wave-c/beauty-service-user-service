package com.wave.user_service;

import org.junit.jupiter.api.Test;

import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

public class ReactiveTest {
    @Test
    void shouldBeNotBlocking() {
        Mono<String> mono = 
            Mono.defer(() -> Mono.just("ok"));
        
        StepVerifier.create(mono)
            .expectNext("ok")
            .verifyComplete();
    }
}
