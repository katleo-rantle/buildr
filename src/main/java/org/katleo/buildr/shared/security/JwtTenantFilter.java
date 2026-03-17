package org.katleo.buildr.shared.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class JwtTenantFilter extends OncePerRequestFilter {

    private final JwtService jwtService; // Your utility to parse JWTs

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        try {
            String authHeader = request.getHeader("Authorization");

            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7);

                // 1. Extract Claims
                UUID tenantId = jwtService.extractClaim(token, "cid");
                String username = jwtService.extractSubject(token);

                if (tenantId != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    // 2. Set the Tenant Context BEFORE hitting the database or services
                    TenantContext.setTenantId(tenantId);

                    // 3. Set Spring Security Context (standard boilerplate)
                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(username, null, new ArrayList<>());
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }

            filterChain.doFilter(request, response);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            // 4. CRITICAL: Wipe the thread clean after the request is finished
            TenantContext.clear();
        }
    }
}
