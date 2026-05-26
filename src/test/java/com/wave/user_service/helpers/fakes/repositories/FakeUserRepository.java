package com.wave.user_service.helpers.fakes.repositories;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.reactivestreams.Publisher;

import com.wave.user_service.helpers.TestData;
import com.wave.user_service.models.User;
import com.wave.user_service.repositories.UserRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class FakeUserRepository implements UserRepository {
    private final Map<UUID, User> users = new HashMap<>();

    @Override
    public <S extends User> Mono<S> save(S entity) {
        if(entity.getId() == null) {
            entity.setId(UUID.randomUUID());
        }
        users.put(entity.getId(), entity);
        TestData.USER_ID = entity.getId();
        return Mono.just(entity);
    }

    @Override
    public <S extends User> Flux<S> saveAll(Iterable<S> entities) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saveAll'");
    }

    @Override
    public <S extends User> Flux<S> saveAll(Publisher<S> entityStream) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saveAll'");
    }

    @Override
    public Mono<User> findById(UUID id) {
        return Mono.justOrEmpty(users.get(id));
    }

    @Override
    public Mono<User> findById(Publisher<UUID> id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public Mono<Boolean> existsById(UUID id) {
        return Mono.just(users.containsKey(id));
    }

    @Override
    public Mono<Boolean> existsById(Publisher<UUID> id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'existsById'");
    }

    @Override
    public Flux<User> findAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    public Flux<User> findAllById(Iterable<UUID> ids) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAllById'");
    }

    @Override
    public Flux<User> findAllById(Publisher<UUID> idStream) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAllById'");
    }

    @Override
    public Mono<Long> count() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'count'");
    }

    @Override
    public Mono<Void> deleteById(UUID id) {
        users.remove(id);
        return Mono.empty();
    }

    @Override
    public Mono<Void> deleteById(Publisher<UUID> id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public Mono<Void> delete(User entity) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public Mono<Void> deleteAllById(Iterable<? extends UUID> ids) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteAllById'");
    }

    @Override
    public Mono<Void> deleteAll(Iterable<? extends User> entities) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteAll'");
    }

    @Override
    public Mono<Void> deleteAll(Publisher<? extends User> entityStream) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteAll'");
    }

    @Override
    public Mono<Void> deleteAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteAll'");
    }

    @Override
    public Mono<User> findByUsername(String username) {
        return Mono.justOrEmpty(users.values().stream()
            .filter(user -> user.getUsername().equals(username))
            .findFirst());
    }
    
}
