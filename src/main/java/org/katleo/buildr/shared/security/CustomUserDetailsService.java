package org.katleo.buildr.shared.security;

import lombok.RequiredArgsConstructor;
import org.katleo.buildr.identity.domain.entities.UserEntity;
import org.katleo.buildr.identity.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // Find your custom UserEntity by email
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        // Return the CustomUserDetails wrapper we built earlier
        return new CustomUserDetails(user);
    }
}
