package com.wave.user_service.dtos.api;

import com.wave.user_service.dtos.UserDto;

public record RegistartionOptionsResponse(
    String challenge,
    String rpId,
    UserDto user
){}
