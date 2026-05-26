package com.wave.user_service.service;

import java.io.IOException;
import java.util.Base64;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.wave.user_service.components.WebAuthnRequestOptionsFactory;
import com.wave.user_service.components.parsers.ClientDataParser;
import com.wave.user_service.dtos.api.RegistrationDataRequest;
import com.wave.user_service.dtos.api.WebAuthnRequestOptions;
import com.wave.user_service.dtos.domain.ParsedClientData;
import com.wave.user_service.exceptions.ChallengeNotFoundException;
import com.wave.user_service.service.contracts.WebAuthnService;
import com.webauthn4j.WebAuthnManager;
import com.webauthn4j.data.RegistrationData;
import com.webauthn4j.data.RegistrationParameters;
import com.webauthn4j.data.RegistrationRequest;
import com.webauthn4j.data.client.Origin;
import com.webauthn4j.data.client.challenge.Challenge;
import com.webauthn4j.data.client.challenge.DefaultChallenge;
import com.webauthn4j.server.ServerProperty;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
@RequiredArgsConstructor
public class WebAuthnServiceImpl implements WebAuthnService {
    private final ChallengeService challengeService;
    private final WebAuthnManager webAuthnManager;

    @Override
    public Mono<WebAuthnRequestOptions> generateAuthenticationOptions(UUID userId) {
        return challengeService
            .generateChallenge(userId)
            .map(challenge -> challenge.getValue())
            .map(WebAuthnRequestOptionsFactory::create);
    }

    @Override
    public Mono<Boolean> verifyRegistrationResponse(
        RegistrationDataRequest request
    ) {
        ParsedClientData parsed;
        try {
            parsed = ClientDataParser.parse(
                request.getClientDataJSON()
            );
        } catch (StreamReadException e) {
            return Mono.error(new RuntimeException("Failed to parse client data"));
        } catch (DatabindException e) {
            return Mono.error(new RuntimeException("Failed to parse client data"));

        } catch (IOException e) {
            return Mono.error(new RuntimeException("Failed to parse client data"));
        }

        Challenge challenge =
            new DefaultChallenge(
                parsed.challenge()
        );

        return challengeService.consume(
            challenge,
            request.getUserId()
        )
        .flatMap(exists -> {
            if (!exists) {
                return Mono.error(
                    new ChallengeNotFoundException(
                        "Challenge not found"
                    )
                );
            }
            return Mono.fromCallable(() -> {
                byte[] attestationObject =
                    Base64.getUrlDecoder()
                        .decode(
                                request.getAttestationObject()
                        );

                    byte[] clientDataJSON =
                        Base64.getUrlDecoder()
                            .decode(
                                request.getClientDataJSON()
                            );

                    RegistrationRequest registrationRequest =
                        new RegistrationRequest(
                            attestationObject,
                            clientDataJSON
                        );

                    RegistrationData registrationData =
                        webAuthnManager.parse(
                            registrationRequest
                        );

                    RegistrationParameters parameters =
                        new RegistrationParameters(
                            ServerProperty.builder()
                                .origins(Set.of(
                                    new Origin("http://localhost:3000")
                                ))
                                .rpId("localhost")
                                .challenge(challenge)
                                .build(),
                                null,
                                true,
                                true
                        );

                        webAuthnManager.verify(
                            registrationData,
                            parameters
                        );

                        return true;
                    });
                })
                .subscribeOn(Schedulers.boundedElastic());
    }

    // @Override
    // public Mono<Boolean> verifyAuthenticationResponse(AuthenticationFinishRequest request) {
    //     return Mono.fromCallable(() -> webAuthnManager.verify(
    //         new RegistrationRequest(
    //             ,
    //             request.clientDataJSON().getBytes()
    //         ))
    //     ).subscribeOn(Schedulers.boundedElastic());
    // }
}
