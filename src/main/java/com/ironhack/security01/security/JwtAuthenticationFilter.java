package com.ironhack.security01.security;

import com.ironhack.security01.config.JwtTokenProvider;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider jwtTokenProvider;

    public JwtAuthenticationFilter(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // 1. Get Authorization header
        String authHeader = request.getHeader("Authorization");

        // 2. Check if header exists and starts with "Bearer "
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            // 3. Extract token (remove "Bearer " prefix)
            String token = authHeader.substring(7);

            // 4. Validate token
            if (jwtTokenProvider.validateToken(token)) {
                // 5. Extract user info from token
                String email = jwtTokenProvider.getEmailFromToken(token);
                String role = jwtTokenProvider.getRoleFromToken(token);

                // 6. Create authentication object
                // The "ROLE_" prefix is required for hasRole() checks in SecurityConfig
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                email,    // principal (who the user is)
                                null,     // credentials (not needed, token already validated)
                                // "ROLE_" prefix is required — Spring Security's hasRole("ADMIN")
                                // internally checks for the authority "ROLE_ADMIN"
                                List.of(new SimpleGrantedAuthority("ROLE_" + role))
                        );

                // 7. Set authentication in SecurityContext
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }

        // 8. Continue filter chain (whether we found a valid token or not)
        filterChain.doFilter(request, response);
    }
}
