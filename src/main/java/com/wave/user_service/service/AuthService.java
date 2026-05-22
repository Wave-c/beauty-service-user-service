package com.wave.user_service.service;

import org.springframework.stereotype.Service;

import com.wave.user_service.dtos.AuthResponse;
import com.wave.user_service.dtos.WebAuthnFinishRequest;
import com.wave.user_service.service.contracts.JwtService;
import com.wave.user_service.service.contracts.WebAuthnService;

import reactor.core.publisher.Mono;

@Service
public class AuthService {

    public AuthService(WebAuthnService webAuthnService, JwtService jwtService) {
        //TODO Auto-generated constructor stub
    }

    public Mono<AuthResponse> finishAuthentication(WebAuthnFinishRequest request) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'finishAuthentication'");
    }
    
}
