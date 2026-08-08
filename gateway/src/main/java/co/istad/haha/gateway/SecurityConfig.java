package co.istad.haha.gateway;

import co.istad.haha.gateway.security.KeycloakRealmRoleConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain bffFilterChain(HttpSecurity http, KeycloakRealmRoleConverter keycloakRealmRoleConverter) throws Exception {

        http.authorizeHttpRequests(endpoints -> endpoints
                .anyRequest().authenticated()
        );

        http.sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        );

        http.csrf(AbstractHttpConfigurer::disable);

        // NextAuth handles login on the frontend; the gateway only validates
        // the bearer token forwarded from the browser and relays the request.
        http.oauth2ResourceServer(oauth2 -> oauth2
                .jwt(jwt -> jwt.jwtAuthenticationConverter(keycloakRealmRoleConverter))
        );

        return http.build();
    }
}
