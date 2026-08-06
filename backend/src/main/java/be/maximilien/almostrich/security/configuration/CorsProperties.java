package be.maximilien.almostrich.security.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "almostrich.security.cors")
public record CorsProperties(List<String> allowedOrigins) {
}
