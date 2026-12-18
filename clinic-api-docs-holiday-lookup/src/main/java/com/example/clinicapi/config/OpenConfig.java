
package com.example.clinicapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI clinicOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Clinic Appointment API")
                        .description("""
                                API for managing clinic appointments
                                and checking Indian public holidays.

                                Appointments cannot be booked on
                                nationwide Indian public holidays.
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Clinic API Team")
                                .email("support@example.com")));
    }
}
