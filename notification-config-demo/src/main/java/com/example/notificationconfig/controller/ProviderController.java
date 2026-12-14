
package com.example.notificationconfig.controller;

import com.example.notificationconfig.config.ProviderProperties;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@RestController
public class ProviderController {

    private final ProviderProperties properties;
    private final Environment environment;

    public ProviderController(
            ProviderProperties properties,
            Environment environment
    ) {
        this.properties = Objects.requireNonNull(
                properties, "Provider properties must be configured"
        );
        this.environment = Objects.requireNonNull(environment);
    }

    @GetMapping("/api/providers")
    public Map<String, Object> getProviders() {

        String smsProvider = Optional.ofNullable(properties.sms())
                .map(ProviderProperties.Sms::provider)
                .orElse("not-configured");

        String emailProvider = Optional.ofNullable(properties.email())
                .map(ProviderProperties.EmailProvider::provider)
                .orElse("not-configured");

        return Map.of(
                "activeProfiles",
                Arrays.asList(environment.getActiveProfiles()),

                "smsProvider",
                smsProvider,

                "emailProvider",
                emailProvider,

                "virtualThreadsEnabled",
                environment.getProperty(
                        "spring.threads.virtual.enabled",
                        Boolean.class,
                        false
                )
        );
    }
}
