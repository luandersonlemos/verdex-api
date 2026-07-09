package com.luandersonlemos.verdex.config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

/**
 * Converte DATABASE_URL (postgres://...) de Render/Railway para JDBC.
 */
public class CloudDatabaseEnvironmentPostProcessor implements EnvironmentPostProcessor {

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        String databaseUrl = environment.getProperty("DATABASE_URL");
        if (databaseUrl == null || databaseUrl.isBlank()) {
            return;
        }
        if (!databaseUrl.startsWith("postgres://") && !databaseUrl.startsWith("postgresql://")) {
            return;
        }

        try {
            URI uri = URI.create(databaseUrl.replace("postgres://", "postgresql://"));
            String userInfo = uri.getUserInfo();

            Map<String, Object> props = new HashMap<>();
            int port = uri.getPort() > 0 ? uri.getPort() : 5432;
            props.put("spring.datasource.url", "jdbc:postgresql://" + uri.getHost() + ":" + port + uri.getPath());

            if (userInfo != null && userInfo.contains(":")) {
                int colon = userInfo.indexOf(':');
                props.put("spring.datasource.username", userInfo.substring(0, colon));
                props.put("spring.datasource.password", userInfo.substring(colon + 1));
            }

            environment.getPropertySources().addFirst(new MapPropertySource("cloudDatabaseUrl", props));
        } catch (IllegalArgumentException ignored) {
            // Mantém spring.datasource.* explícito do profile prod
        }
    }
}
