package me.specter.spring_boot_demo_02.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    
    @Value("${application.security.allowed-api-patterns}")
    private String [] ALLOWING_LIST;

    @Value("${application.security.blocked-api-patterns}")
    private String [] BLOCKING_LIST;

    private final KeycloakJwtAuthenticationConverter keycloakJwtAuthenticationConverter;

    @Bean SecurityFilterChain filterChain(final HttpSecurity http) throws Exception {
        http
            // Stateless => No CSRF Protection Need
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(auth -> 
                auth
                    .requestMatchers(ALLOWING_LIST).permitAll()
                    .requestMatchers(BLOCKING_LIST).denyAll()
                    .anyRequest().authenticated()
            ).oauth2ResourceServer(
                auth -> 
                    auth.jwt(jwt -> jwt.jwtAuthenticationConverter(this.keycloakJwtAuthenticationConverter))
            )
        ;
        
        return http.build();
    }
    
}
