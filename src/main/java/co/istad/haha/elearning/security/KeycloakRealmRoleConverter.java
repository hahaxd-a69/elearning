package co.istad.haha.elearning.security;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;


@Component
public class KeycloakRealmRoleConverter
        implements Converter<Jwt, AbstractAuthenticationToken> {

    @Override
    @SuppressWarnings("unchecked")
    public AbstractAuthenticationToken convert(Jwt jwt) {
        Map<String, Object> realmAccess =
                (Map<String, Object>) jwt.getClaims().get("realm_access");

        Collection<GrantedAuthority> authorities = Optional.ofNullable(realmAccess)
                .map(ra -> (Collection<String>) ra.get("roles"))
                .orElseGet(Collections::emptyList)
                .stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                .collect(Collectors.toList());

        // "preferred_username" is nicer than the raw UUID subject in logs
        String principal = jwt.getClaimAsString("preferred_username");

        return new JwtAuthenticationToken(
                jwt, authorities, principal != null ? principal : jwt.getSubject());
    }
}
