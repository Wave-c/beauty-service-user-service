package com.wave.user_service.service;

import org.springframework.stereotype.Service;

import com.webauthn4j.data.client.challenge.Challenge;

import reactor.core.publisher.Mono;

@Service
public class ChallengeService {

    public Challenge generateChallenge() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'generateChallenge'");
    }

    public Mono<Boolean> exists(Challenge challenge) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'exists'");
    }

    public Mono<Boolean> consume(Challenge challenge) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'consume'");
    }

}
