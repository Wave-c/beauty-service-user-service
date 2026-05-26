package com.wave.user_service.dtos;

import java.util.UUID;

public record UserDto(
    UUID id,
    String username
) {
    
}
