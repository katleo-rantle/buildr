package org.katleo.buildr.identity.service.impl;

import org.katleo.buildr.identity.domain.CreateUserRequest;
import org.katleo.buildr.identity.domain.entities.UserEntity;
import org.katleo.buildr.identity.repository.UserRepository;
import org.katleo.buildr.identity.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserEntity createUser(CreateUserRequest request) {
        Instant now = Instant.now();
        UserEntity newUser = new UserEntity(
                null,
                request.email(),
                passwordEncoder.encode(request.password()),
                request.firstName(),
                request.lastName(),
                request.role()
        );
        return userRepository.save(newUser);
    }
    public Optional<UserEntity> findByEmail(String email){
        return userRepository.findByEmail(email);
    }
}
