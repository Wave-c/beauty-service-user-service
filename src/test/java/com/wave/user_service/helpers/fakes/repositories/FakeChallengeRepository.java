package com.wave.user_service.helpers.fakes.repositories;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import com.wave.user_service.repositories.contacts.ChallengeRepository;

import reactor.core.publisher.Mono;

public class FakeChallengeRepository implements ChallengeRepository {
    private final Map<String, String> challenges = new HashMap<>();

    @Override
    public Mono<Void> store(byte[] challenge, String target) {
        challenges.put(target, Base64.getEncoder().encodeToString(challenge));
        return Mono.empty();
    }

    @Override
    public Mono<Boolean> exists(byte[] challenge, String target) {
        var temp = challenges.get(target);
        if(temp == null) {
            return Mono.just(false);
        }
        return Mono.just(temp)
            .map(value -> value != null 
                && Base64.getEncoder().encodeToString(challenge).equals(value));
    }

    @Override
    public Mono<Void> delete(String target) {
        challenges.remove(target);
        return Mono.empty();
    }

    @Override
    public Mono<Boolean> existsByUserId(String target) {
        return Mono.just(challenges.containsKey(target));
    }
    
}
