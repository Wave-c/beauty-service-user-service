package com.wave.user_service.helpers;

import com.wave.user_service.dtos.WebAuthnFinishRequest;

public final class TestData {

    private TestData() {
    }

    public static WebAuthnFinishRequest validRequest() {

        return new WebAuthnFinishRequest(
                "valid-credential",
                "client-data-json",
                "authenticator-data",
                "signature"
        );
    }

    public static WebAuthnFinishRequest invalidRequest() {

        return new WebAuthnFinishRequest(
                "invalid",
                "bad",
                "bad",
                "bad"
        );
    }
}
