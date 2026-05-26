package com.wave.user_service.dtos.domain;

public record ParsedClientData(
    String challenge,
    String origin,
    String type
) {
    
}
