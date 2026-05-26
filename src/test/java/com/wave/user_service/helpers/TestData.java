package com.wave.user_service.helpers;

import java.util.UUID;

import com.wave.user_service.dtos.api.AuthenticationFinishRequest;
import com.wave.user_service.dtos.api.RegistrationDataRequest;

public final class TestData {
    public static UUID USER_ID = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");

    private TestData() {
    }

    public static String validUsername() {
        return "alex";
    }

    public static String invalidUsername() {
        return "invalid";
    }

    public static UUID validUserId() {
        return USER_ID;
    }

    public static UUID invalidUserId() {
        return UUID.fromString("00000000-0000-0000-0000-000000000000");
    }

    public static AuthenticationFinishRequest validRequest() {

        return new AuthenticationFinishRequest(
                validUserId(),
                "valid-credential",
                "client-data-json",
                "authenticator-data",
                "signature"
        );
    }

    public static AuthenticationFinishRequest invalidRequest() {

        return new AuthenticationFinishRequest(

                invalidUserId(),
                "invalid",
                "bad",
                "bad",
                "bad"
        );
    }

    public static RegistrationDataRequest validRegistrationRequest() {
        return new RegistrationDataRequest(
            "valid-credential-id",
            "valid-attestation",
            "valid-client-data-json",
            validUserId()
        );
    }
}
