package com.seatsync.core.security;

import com.nimbusds.jose.jwk.source.ImmutableSecret;
import lombok.Getter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.List;

@Configuration
public class JwtConfig {

    @Value("${seatsync.jwt.secret}")
    private String secret;

    @Getter
    @Value("${seatsync.jwt.issuer}")
    private String issuer;

    @Getter
    @Value("${seatsync.jwt.audience}")
    private String audience;

    @Getter
    @Value("${seatsync.jwt.ttl}")
    private Duration ttl;


    @Bean
    public SecretKey jwtSigningKey() {

        byte[] keyBytes = Base64.getDecoder().decode(secret);

        if (keyBytes.length < 32) {
            throw new IllegalArgumentException(
                    "JWT secret must contain at least 32 bytes"
            );
        }

        return new SecretKeySpec(keyBytes, "HmacSHA256");
    }


    @Bean
    public JwtEncoder jwtEncoder(SecretKey jwtSigningKey) {

        return new NimbusJwtEncoder(
                new ImmutableSecret<>(jwtSigningKey)
        );
    }


    @Bean
    public JwtDecoder jwtDecoder(SecretKey jwtSigningKey) {

        NimbusJwtDecoder decoder = NimbusJwtDecoder
                .withSecretKey(jwtSigningKey)
                .macAlgorithm(MacAlgorithm.HS256)
                .build();

        JwtClaimValidator<List<String>> audienceValidator =
                new JwtClaimValidator<>(
                        JwtClaimNames.AUD,
                        aud -> aud != null && aud.contains(audience)
                );

        JwtClaimValidator<Instant> expiryRequired =
                new JwtClaimValidator<>(
                        JwtClaimNames.EXP,
                        exp -> exp != null
                );

        decoder.setJwtValidator(
                new DelegatingOAuth2TokenValidator<>(
                        JwtValidators.createDefaultWithIssuer(issuer),
                        audienceValidator,
                        expiryRequired
                )
        );

        return decoder;
    }
}