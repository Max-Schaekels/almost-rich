package be.maximilien.almostrich.security.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;


@ConfigurationProperties(prefix = "almostrich.security.refresh-cookie")
public record RefreshCookieProperties(
        String name,
        String path,
        String sameSite,
        boolean secure
) {
}
