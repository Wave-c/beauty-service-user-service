package com.wave.user_service.helpers.fakes.repositories;

import java.util.HashSet;
import java.util.Set;

import org.reactivestreams.Publisher;

import com.wave.user_service.models.Credential;
import com.wave.user_service.repositories.CredentialRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class FakeCredentialRepository implements CredentialRepository {
    private final Set<Credential> credentials = new HashSet<>();

    @Override
    public <S extends Credential> Mono<S> save(S entity) {
        credentials.add(entity);
        return Mono.just(entity);
    }

    @Override
    public <S extends Credential> Flux<S> saveAll(Iterable<S> entities) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saveAll'");
    }

    @Override
    public <S extends Credential> Flux<S> saveAll(Publisher<S> entityStream) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saveAll'");
    }

    @Override
    public Mono<Credential> findById(String id) {
        return Mono.justOrEmpty(
            credentials.stream()
                .filter(cred -> cred.getId().equals(id)).findFirst());
    }

    @Override
    public Mono<Credential> findById(Publisher<String> id) {
        return id instanceof Mono<String> ? ((Mono<String>) id).flatMap(this::findById) : Mono.empty();
    }

    @Override
    public Mono<Boolean> existsById(String id) {
        return Mono.just(
            credentials.stream()
                .anyMatch(cred -> cred.getId().equals(id)));
    }

    @Override
    public Mono<Boolean> existsById(Publisher<String> id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'existsById'");
    }

    @Override
    public Flux<Credential> findAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    public Flux<Credential> findAllById(Iterable<String> ids) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAllById'");
    }

    @Override
    public Flux<Credential> findAllById(Publisher<String> idStream) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAllById'");
    }

    @Override
    public Mono<Long> count() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'count'");
    }

    @Override
    public Mono<Void> deleteById(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public Mono<Void> deleteById(Publisher<String> id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public Mono<Void> delete(Credential entity) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public Mono<Void> deleteAllById(Iterable<? extends String> ids) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteAllById'");
    }

    @Override
    public Mono<Void> deleteAll(Iterable<? extends Credential> entities) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteAll'");
    }

    @Override
    public Mono<Void> deleteAll(Publisher<? extends Credential> entityStream) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteAll'");
    }

    @Override
    public Mono<Void> deleteAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteAll'");
    }
    
}
