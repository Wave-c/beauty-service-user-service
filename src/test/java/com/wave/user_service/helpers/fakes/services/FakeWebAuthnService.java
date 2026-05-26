package com.wave.user_service.helpers.fakes.services;

import java.util.List;
import java.util.UUID;

import com.wave.user_service.dtos.AllowCredential;
import com.wave.user_service.dtos.api.RegistrationDataRequest;
import com.wave.user_service.dtos.api.WebAuthnRequestOptions;
import com.wave.user_service.service.contracts.WebAuthnService;

import reactor.core.publisher.Mono;

public class FakeWebAuthnService implements WebAuthnService {
    private RuntimeException error;

    public void failWith(
            RuntimeException error
    ) {
        this.error = error;
    }

    @Override
    public Mono<WebAuthnRequestOptions> generateAuthenticationOptions(UUID userId) {
        return Mono.just(new WebAuthnRequestOptions(
            "fake-challenge", 
            "localhost", 
            List.of(
                new AllowCredential(UUID.randomUUID(), "fake-public-key")
            )));
    }

    @Override
    public Mono<Boolean> verifyRegistrationResponse(
                RegistrationDataRequest request
    ) {

        if (error != null) {
            return Mono.error(error);
        }

        return Mono.just(true);
    }
}
