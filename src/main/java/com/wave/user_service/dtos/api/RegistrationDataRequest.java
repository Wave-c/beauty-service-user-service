package com.wave.user_service.dtos.api;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationDataRequest {
    private String credentialId;
    private String attestationObject;
    private String clientDataJSON;
    private UUID userId;
}
