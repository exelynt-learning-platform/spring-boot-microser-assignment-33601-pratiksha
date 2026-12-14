
package com.example.notificationconfig.controller;

import com.example.notificationconfig.config.ProviderProperties;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.Map;

@RestController
public class ProviderController {

    private final ProviderProperties properties;
    private final Environment environment;

    public ProviderController(
            ProviderProperties properties,
            Environment environment
    ) {
        this.properties = properties;
        this.environment = environment;
    }

    @GetMapping("/api/providers")
    public Map<String, Object> getProviders() {

        return Map.of(
                "activeProfiles",
                Arrays.asList(environment.getActiveProfiles()),
                "smsProvider",
                properties.sms().provider(),
                "emailProvider",
                properties.email().provider(),
                "virtualThreadsEnabled",
                environment.getProperty(
                        "spring.threads.virtual.enabled",
                        Boolean.class,
                        false
                )
        );
    }
}
