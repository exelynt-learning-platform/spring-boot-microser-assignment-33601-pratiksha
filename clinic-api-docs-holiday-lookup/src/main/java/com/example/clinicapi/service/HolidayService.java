
package com.example.clinicapi.service;

import com.example.clinicapi.client.PublicHolidayClient;
import com.example.clinicapi.dto.PublicHoliday;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class HolidayService {

    private final PublicHolidayClient holidayClient;

    public HolidayService(PublicHolidayClient holidayClient) {
        this.holidayClient = holidayClient;
    }

    public List<PublicHoliday> getHolidays(
            int year, String countryCode) {

        return holidayClient.getPublicHolidays(
                year, countryCode.toUpperCase());
    }

    public boolean isPublicHoliday(LocalDate date) {

        List<PublicHoliday> holidays =
                getHolidays(date.getYear(), "IN");

        return holidays.stream()
                .anyMatch(holiday ->
                        date.equals(holiday.date())
                                && holiday.global());
    }
}
