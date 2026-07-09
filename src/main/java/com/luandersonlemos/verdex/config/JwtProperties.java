package com.luandersonlemos.verdex.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "verdex.jwt")
public record JwtProperties(String secret, long expirationMs) {
}
