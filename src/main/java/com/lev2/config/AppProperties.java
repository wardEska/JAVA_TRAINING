package com.lev2.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

/**
 * Type-safe view over the {@code info.app.*} keys in application.properties.
 * Inject it anywhere instead of scattering @Value("${info.app.name}") strings.
 */
@ConfigurationProperties(prefix = "info.app")
public record AppProperties(
        @DefaultValue("Library") String name,
        @DefaultValue("") String description,
        @DefaultValue("0.0.1") String version
) {
}
