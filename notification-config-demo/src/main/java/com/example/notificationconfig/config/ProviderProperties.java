
package com.example.notificationconfig.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix = "app.providers")
@Validated
public record ProviderProperties(

        @NotNull
        @Valid
        Sms sms,

        @NotNull
        @Valid
        EmailProvider email

) {

    public record Sms(
            @NotBlank String provider,
            @NotBlank String baseUrl,
            @NotBlank String apiKey
    ) {}

    public record EmailProvider(
            @NotBlank String provider,
            @NotBlank String host,
            @Min(1)
            @Max(65535)
            int port,
            @NotBlank String username,
            @NotBlank String password,
            @NotBlank
            @Email
            String from
    ) {}
}
