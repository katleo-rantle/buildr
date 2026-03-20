package org.katleo.buildr.identity.domain;

import org.katleo.buildr.identity.domain.entities.Role;

public record CreateUserRequest(
        String email,
        String password,
        String firstName,
        String lastName,
        Role role
) {
}
