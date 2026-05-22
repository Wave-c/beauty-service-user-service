package com.wave.user_service.dtos;

public record WebAuthnFinishRequest(
    String credential,
    String clientDataJSON,
    String authenticatorData,
    String signature
) {
    
}
