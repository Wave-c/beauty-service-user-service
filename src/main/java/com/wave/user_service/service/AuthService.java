package com.wave.user_service.service;

import org.springframework.stereotype.Service;

import com.wave.user_service.dtos.api.AuthResponse;
import com.wave.user_service.dtos.api.AuthenticationFinishRequest;
import com.wave.user_service.dtos.api.WebAuthnRequestOptions;
import com.wave.user_service.service.contracts.JwtService;
import com.wave.user_service.service.contracts.WebAuthnService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final WebAuthnService webAuthnService;
    private final JwtService jwtService;
    private final ChallengeService challengeService;
    private final UserService userService;

    public Mono<AuthResponse> finishAuthentication(AuthenticationFinishRequest request) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'finishAuthentication'");
    }

    public Mono<WebAuthnRequestOptions> startAuthentication(String username) {
        return userService.getByUsername(username)
            .flatMap(user -> webAuthnService.generateAuthenticationOptions(user.getId()));
    }
}
