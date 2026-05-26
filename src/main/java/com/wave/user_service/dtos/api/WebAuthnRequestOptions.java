package com.wave.user_service.dtos.api;

import java.util.List;

import com.wave.user_service.dtos.AllowCredential;

public record WebAuthnRequestOptions(
    String challenge,
    String rpId,
    List<AllowCredential> allowCredentials
) {

}
