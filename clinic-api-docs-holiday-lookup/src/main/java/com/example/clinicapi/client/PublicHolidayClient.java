
package com.example.clinicapi.client;

import com.example.clinicapi.dto.PublicHoliday;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.List;

@HttpExchange("/api/v3/PublicHolidays")
public interface PublicHolidayClient {

    @GetExchange("/{year}/{countryCode}")
    List<PublicHoliday> getPublicHolidays(
            @PathVariable("year") int year,
            @PathVariable("countryCode") String countryCode
    );
}
