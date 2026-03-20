package org.katleo.buildr.identity.service;


import lombok.extern.slf4j.Slf4j;
import org.katleo.buildr.identity.domain.CreateUserRequest;
import org.katleo.buildr.identity.domain.entities.Role;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class BootstrapRunner implements ApplicationRunner {

    private final UserService userService;
    private final Environment environment;

    public BootstrapRunner(UserService userService, Environment environment) {
        this.userService = userService;
        this.environment = environment;
    }

    @Override
    public void run(ApplicationArguments args) {
        bootstrapAdmin();
    }

    private void bootstrapAdmin() {
        log.info("Raw property value: {}",
                environment.getProperty("BOOTSTRAP_ADMIN_ENABLED"));

        boolean enabled = environment.getProperty(
                "BOOTSTRAP_ADMIN_ENABLED",
                Boolean.class,
                false
        );

        log.info("Bootstrap enabled: {}", enabled);

        if (!enabled) return;

        String email = environment.getProperty("BOOTSTRAP_ADMIN_EMAIL");
        String password = environment.getProperty("BOOTSTRAP_ADMIN_PASSWORD");

        if (email == null || password == null) {
            throw new IllegalStateException(
                    "Bootstrap enabled but email/password not configured."
            );
        }

        userService.findByEmail(email).ifPresentOrElse(
                user -> log.info("Admin already exists: {}", email),
                () -> {
                    CreateUserRequest request =
                            new CreateUserRequest(email, password,"Super", "Admin", Role.SUPER_ADMIN);

                    userService.createUser(request);
                    log.info("Admin created: {}", email);
                }
        );
    }
}
