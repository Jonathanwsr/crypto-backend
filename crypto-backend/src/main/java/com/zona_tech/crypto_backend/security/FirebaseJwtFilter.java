package com.zona_tech.crypto_backend.security;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseToken;
import com.zona_tech.crypto_backend.entity.User;
import com.zona_tech.crypto_backend.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;

@Component
public class FirebaseJwtFilter extends OncePerRequestFilter {

    private final UserRepository userRepository;

    public FirebaseJwtFilter(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        final String authorizationHeader = request.getHeader("Authorization");

        String token = null;
        FirebaseToken decodedToken = null;

        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            token = authorizationHeader.substring(7);
            try {
                decodedToken = FirebaseAuth.getInstance().verifyIdToken(token);
            } catch (Exception e) {
                logger.warn("Token JWT inválido: " + e.getMessage());
            }
        }

        if (decodedToken != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            String uid = decodedToken.getUid();
            String email = decodedToken.getEmail();

            // Sincroniza usuário com banco
            User user = syncUser(uid, email);

            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(
                            uid,      // UID do Firebase como principal
                            null,
                            new ArrayList<>()
                    );

            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }

        filterChain.doFilter(request, response);
    }

    private User syncUser(String uid, String email) {
        Optional<User> existing = userRepository.findById(uid);

        if (existing.isPresent()) {
            User user = existing.get();
            if (email != null && !email.equals(user.getEmail())) {
                user.setEmail(email);
                userRepository.save(user);
            }
            return user;
        }


        User newUser = new User();
        newUser.setFirebaseUid(uid);
        newUser.setEmail(email);
        newUser.setSubscriptionStatus("free");

        return userRepository.save(newUser);
    }
}
