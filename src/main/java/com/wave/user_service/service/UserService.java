package com.wave.user_service.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.wave.user_service.dtos.UserDto;
import com.wave.user_service.models.User;
import com.wave.user_service.models.UserStatus;
import com.wave.user_service.repositories.UserRepository;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public Mono<User> registerUser(UserDto userDto) {
        User user = new User();
        user.setUsername(userDto.username());
        user.setStatus(UserStatus.PENDING);
        return userRepository.save(user);
    }

    public Mono<Void> activateUser(UUID id) {
        return userRepository.findById(id)
            .switchIfEmpty(Mono.error(new RuntimeException("User not found")))
            .flatMap(user -> {
                user.setStatus(UserStatus.ACTIVE);
                return userRepository.save(user);
            })
            .then();
    }

    public Mono<Void> banUser(UUID id) {
        return userRepository.findById(id)
            .switchIfEmpty(Mono.error(new RuntimeException("User not found")))
            .flatMap(user -> {
                user.setStatus(UserStatus.BANNED);
                return userRepository.save(user);
            })
            .then();
    }

    public Mono<User> getByUsername(String username) {
        return userRepository.findByUsername(username)
            .switchIfEmpty(Mono.error(new RuntimeException("User not found")));
    }
}
