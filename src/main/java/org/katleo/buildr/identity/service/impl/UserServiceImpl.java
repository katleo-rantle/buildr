package org.katleo.buildr.identity.service.impl;

import org.katleo.buildr.identity.domain.CreateUserRequest;
import org.katleo.buildr.identity.domain.entities.Role;
import org.katleo.buildr.identity.domain.entities.User;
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
    public User createUser(CreateUserRequest request) {
        Instant now = Instant.now();
        User  newUser = new User(
                null,
                request.email(),
                passwordEncoder.encode(request.password()),
                request.name(),
                now,
                request.role()
        );
        return userRepository.save(newUser);
    }
    public Optional<User> findByEmail(String email){
        return userRepository.findByEmail(email);
    }
}
