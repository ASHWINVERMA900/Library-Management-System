package com.av.libraryManagement.jwt;

import com.av.libraryManagement.repositories.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Component
@Getter
@Setter
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    // @Autowired
    private final JwtService jwtService;
    // @Autowired
    private final UserRepository userRepository; // always use all args constructor for final

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain)
            throws ServletException, IOException {
        final String authHeader = request.getHeader("Authorization");
        final String jwtToken;
        final String username;

        // check if authorization header is present or start with bearer
        if (authHeader == null || !authHeader.startsWith("Bearer")) {
            filterChain.doFilter(request, response);
            return;
        }
        // Extract jwt token from header
        jwtToken = authHeader.substring(7);
        username = jwtService.extractUsername(jwtToken);

        // check if we have a username and no authentication done yet
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            var userDetail = userRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            // validate the token
            if (jwtService.isTokenValid(jwtToken, userDetail)) {
                // create the authentication with userRoles
                List<SimpleGrantedAuthority> authorities = userDetail.getRole().stream()
                        .map(SimpleGrantedAuthority::new).collect(Collectors.toList());
                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                        userDetail, null, authorities);
                // set authentication details
                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                // update security context with authentication
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }
        }
    }
}
