
package com.example.clinicapi.config;

import com.example.clinicapi.client.PublicHolidayClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class HolidayClientConfig {

    @Bean
    public RestClient holidayRestClient(
            @Value("${holiday.api.base-url}") String baseUrl) {

        return RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    @Bean
    public PublicHolidayClient publicHolidayClient(
            RestClient holidayRestClient) {

        RestClientAdapter adapter =
                RestClientAdapter.create(holidayRestClient);

        HttpServiceProxyFactory factory =
                HttpServiceProxyFactory.builderFor(adapter)
                        .build();

        return factory.createClient(PublicHolidayClient.class);
    }
}
