package com.wave.user_service.dtos.api;

import java.util.UUID;

public record AuthenticationFinishRequest(
        UUID userId,
        String credentialId,
        String clientDataJSON,
        String authenticatorData,
        String signature
) {
}
