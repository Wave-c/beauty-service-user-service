package com.wave.user_service.repositories;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.wave.user_service.models.Credential;

@Repository
public interface CredentialRepository extends ReactiveCrudRepository<Credential, String> {
    
}
