package org.katleo.buildr.identity.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.katleo.buildr.shared.security.CustomUserDetails;
import org.katleo.buildr.identity.dto.AuthRequest;
import org.katleo.buildr.identity.dto.AuthResponse;
import org.katleo.buildr.shared.security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody  @Valid AuthRequest request){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
        ));
        Object principal = authentication.getPrincipal();
        if(!(principal instanceof CustomUserDetails user)){
            throw new IllegalStateException("Authentication principle is not is not of type CustomerUserDetails");
        }
    UUID cid = user.getCompanyId();
        String cidStr = (cid != null) ? cid.toString() : null;

        String primaryRole = user.getAuthorities().stream()
                .findFirst()
                .map(GrantedAuthority::getAuthority)
                .orElse("ROLE_USER");
        String jwt = jwtService.generateToken(user, cidStr);

        return ResponseEntity.ok(new AuthResponse(
                jwt,
                user.getUsername(),
                primaryRole,
                cidStr
        ));

    }
}

