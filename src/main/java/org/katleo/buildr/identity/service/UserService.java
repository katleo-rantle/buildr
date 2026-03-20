package org.katleo.buildr.identity.service;

import org.katleo.buildr.identity.domain.CreateUserRequest;
import org.katleo.buildr.identity.domain.entities.UserEntity;

import java.util.Optional;

public interface UserService {
    UserEntity createUser(CreateUserRequest request);
    Optional<UserEntity> findByEmail(String email);

}