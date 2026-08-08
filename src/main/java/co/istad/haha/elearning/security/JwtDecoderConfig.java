//package co.istad.haha.elearning.security;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
//import org.springframework.security.oauth2.core.OAuth2TokenValidator;
//import org.springframework.security.oauth2.jwt.*;
//@Configuration
//public class JwtDecoderConfig {
//
//    @Value("${spring.security.oauth2.resourceserver.jwt.jwk-set-uri}")
//    private String jwkSetUri;
//
//    @Value("${keycloak.issuer-uri}")
//    private String issuerUri;
//
//    @Bean
//    public JwtDecoder jwtDecoder() {
//        NimbusJwtDecoder decoder = NimbusJwtDecoder
//                .withJwkSetUri(jwkSetUri)
//                .build();
//
//        OAuth2TokenValidator<Jwt> withIssuer = new JwtIssuerValidator(issuerUri);
//        OAuth2TokenValidator<Jwt> withTimestamp = new JwtTimestampValidator();
//
//        decoder.setJwtValidator(
//                new DelegatingOAuth2TokenValidator<>(withTimestamp, withIssuer));
//
//        return decoder;
//    }
//}
