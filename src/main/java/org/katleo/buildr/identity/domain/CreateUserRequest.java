package org.katleo.buildr.identity.domain;

import org.katleo.buildr.identity.domain.entities.Role;

public record CreateUserRequest(
        String email,
        String password,
        String name,
        Role role
) {
}
