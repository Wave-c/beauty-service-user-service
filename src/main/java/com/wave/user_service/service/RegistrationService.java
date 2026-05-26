package com.wave.user_service.service;


import java.util.Base64;

import org.springframework.stereotype.Service;

import com.wave.user_service.dtos.RegistrationFinishResponse;
import com.wave.user_service.dtos.UserDto;
import com.wave.user_service.dtos.api.RegistartionOptionsResponse;
import com.wave.user_service.dtos.api.RegistrationDataRequest;
import com.wave.user_service.service.contracts.WebAuthnService;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class RegistrationService {
    private final ChallengeService challengeService;
    private final UserService userService;
    private final WebAuthnService webAuthnService;

    public Mono<RegistartionOptionsResponse> startRegistration(String username) {
        return userService.registerUser(new UserDto(null, username))
            .flatMap(user -> challengeService.generateChallenge(user.getId())
                .map(challenge ->
                    new RegistartionOptionsResponse(
                        Base64.getEncoder().encodeToString(challenge.getValue()), 
                        "localhost", 
                        new UserDto(user.getId(), user.getUsername())))
        );
    }

    public Mono<RegistrationFinishResponse> finishRegistration(RegistrationDataRequest request) {
        return webAuthnService.verifyRegistrationResponse(
            request
        ).map(RegistrationFinishResponse::new);

    }

}
