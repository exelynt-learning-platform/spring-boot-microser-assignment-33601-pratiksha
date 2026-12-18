
package com.example.clinicapi.controller;

import com.example.clinicapi.dto.PublicHoliday;
import com.example.clinicapi.service.HolidayService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/holidays")
@Tag(name = "Public Holidays",
        description = "Public holiday lookup endpoints")
public class HolidayController {

    private final HolidayService holidayService;

    public HolidayController(HolidayService holidayService) {
        this.holidayService = holidayService;
    }

    @GetMapping("/{year}")
    @Operation(
            summary = "Get public holidays",
            description = """
                    Retrieves public holidays for a given year
                    and country. The default country is India (IN).
                    """,
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Public holidays retrieved",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(
                                            implementation = PublicHoliday.class),
                                    examples = @ExampleObject(
                                            value = """
                                                    [
                                                      {
                                                        "date": "2027-01-26",
                                                        "localName": "Republic Day",
                                                        "name": "Republic Day",
                                                        "countryCode": "IN",
                                                        "fixed": true,
                                                        "global": true,
                                                        "counties": null,
                                                        "launchYear": null,
                                                        "types": ["Public"]
                                                      }
                                                    ]
                                                    """)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "502",
                            description = "Holiday provider unavailable"
                    )
            }
    )
    public List<PublicHoliday> getHolidays(
            @Parameter(
                    description = "Calendar year",
                    example = "2027")
            @PathVariable int year,

            @Parameter(
                    description = "Two-letter country code",
                    example = "IN")
            @RequestParam(defaultValue = "IN") String countryCode) {

        return holidayService.getHolidays(year, countryCode);
    }
}
