package com.wave.user_service.components;

import java.util.Base64;

import com.wave.user_service.dtos.api.WebAuthnRequestOptions;

public class WebAuthnRequestOptionsFactory {
    public static WebAuthnRequestOptions create(byte[] challenge) {
        return new WebAuthnRequestOptions(
            Base64.getEncoder().encodeToString(challenge), "localhost", null);
    }
}
