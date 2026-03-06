package com.zona_tech.crypto_backend.config;

import com.zona_tech.crypto_backend.security.FirebaseJwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final FirebaseJwtFilter firebaseJwtFilter;

    public SecurityConfig(FirebaseJwtFilter firebaseJwtFilter) {
        this.firebaseJwtFilter = firebaseJwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                // Desabilitar CSRF (não necessário para APIs REST stateless)
                .csrf(csrf -> csrf.disable())

                // Não criar sessões (stateless)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth
                        // O endpoint do webhook do Asaas deve ser liberado
                        .requestMatchers("/api/webhooks/assas").permitAll()

                        // Outras rotas públicas
                        .requestMatchers("/api/public/**").permitAll()

                        // Todas as outras precisam de autenticação
                        .anyRequest().authenticated()
                )

                // Adicionar o filtro JWT do Firebase antes do filtro de autenticação padrão
                .addFilterBefore(firebaseJwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}