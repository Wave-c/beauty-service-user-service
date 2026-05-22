package com.wave.user_service.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/auth/webauthn")
public class WebAuthnController {
    @GetMapping("/challenge")
    public Mono<ResponseEntity<?>> generateChallenge() {
        return Mono.just(ResponseEntity.ok().build());
    }
    
    @PostMapping("/verify-assertion")
    public Mono<ResponseEntity<?>> verifyAssertion(@RequestBody String entity) {
        //TODO: process POST request
        
        return Mono.just(ResponseEntity.ok().build());
    }
    
}
