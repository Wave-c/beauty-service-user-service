package com.wave.user_service.auth;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import com.wave.user_service.dtos.api.RegistrationDataRequest;
import com.wave.user_service.exceptions.ChallengeNotFoundException;
import com.wave.user_service.helpers.TestData;
import com.wave.user_service.helpers.fakes.repositories.FakeChallengeRepository;
import com.wave.user_service.helpers.fakes.repositories.FakeUserRepository;
import com.wave.user_service.helpers.fakes.services.FakeWebAuthnService;
import com.wave.user_service.repositories.contacts.ChallengeRepository;
import com.wave.user_service.service.ChallengeService;
import com.wave.user_service.service.RegistrationService;
import com.wave.user_service.service.UserService;

import reactor.test.StepVerifier;

public class RegistrationServiceTest {
    private final ChallengeRepository challengeRepository = new FakeChallengeRepository();
    private final RegistrationService registrationService = new RegistrationService(
        new ChallengeService(
            challengeRepository
        ), 
        new UserService(
            new FakeUserRepository()
        ),
        new FakeWebAuthnService()
    );
    
    @Test
    void shouldStoreChallenge() {
        StepVerifier.create(
                registrationService.startRegistration(
                        TestData.validUsername()
                )
        )
        .assertNext(options -> {

            assertNotNull(
                    options.challenge()
            );
        })
        .verifyComplete();

        StepVerifier.create(
                challengeRepository.existsByUserId(
                    TestData.validUserId().toString()
                )
        )
        .expectNext(true)
        .verifyComplete();
    }

    @Test
    void shouldReturnRegistrationOptions() {

        StepVerifier.create(
                registrationService.startRegistration(
                        TestData.validUsername()
                )
        )
        .assertNext(options -> {

            assertEquals(
                    "localhost",
                    options.rpId()
            );

            assertEquals(
                    TestData.validUserId(),
                    options.user().id()
            );

            assertEquals(
                    TestData.validUsername(),
                    options.user().username()
            );

            assertNotNull(
                    options.challenge()
            );
        })
        .verifyComplete();
    }

    @Test
    void shouldFailWhenChallengeDoesNotExist() {

        RegistrationDataRequest request =
                TestData.validRegistrationRequest();

        StepVerifier.create(
                registrationService.finishRegistration(
                        request
                )
        )
        .expectError(
                ChallengeNotFoundException.class
        )
        .verify();
    }
}
