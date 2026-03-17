package org.katleo.buildr.identity.service;

import org.katleo.buildr.identity.domain.CreateUserRequest;
import org.katleo.buildr.identity.domain.entities.User;

import java.util.Optional;

public interface UserService {
    User createUser(CreateUserRequest request);
    Optional<User> findByEmail(String email);

}