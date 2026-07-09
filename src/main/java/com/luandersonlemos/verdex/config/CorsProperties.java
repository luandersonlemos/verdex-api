package com.luandersonlemos.verdex.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@ConfigurationProperties(prefix = "verdex.cors")
public class CorsProperties {

    private List<String> allowedOrigins = new ArrayList<>(List.of(
            "http://localhost:5174",
            "http://localhost:5173",
            "https://fintech-app-nine-tan.vercel.app"
    ));

    public List<String> allowedOrigins() {
        return allowedOrigins;
    }

    public void setAllowedOrigins(List<String> allowedOrigins) {
        if (allowedOrigins == null || allowedOrigins.isEmpty()) {
            return;
        }
        if (allowedOrigins.size() == 1 && allowedOrigins.get(0).contains(",")) {
            this.allowedOrigins = splitOrigins(allowedOrigins.get(0));
            return;
        }
        this.allowedOrigins = allowedOrigins;
    }

    private static List<String> splitOrigins(String value) {
        return Arrays.stream(value.split(","))
                .map(String::trim)
                .filter(origin -> !origin.isEmpty())
                .toList();
    }
}
