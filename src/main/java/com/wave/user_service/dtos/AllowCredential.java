package com.wave.user_service.dtos;

import java.util.UUID;

public record AllowCredential(
    UUID id,
    String type
) {

}
