package com.wave.user_service.service.contracts;

import java.util.UUID;

import com.wave.user_service.dtos.api.RegistrationDataRequest;
import com.wave.user_service.dtos.api.WebAuthnRequestOptions;

import reactor.core.publisher.Mono;

public interface WebAuthnService {
    public Mono<WebAuthnRequestOptions> generateAuthenticationOptions(UUID userId);

    Mono<Boolean> verifyRegistrationResponse(RegistrationDataRequest request);
}
