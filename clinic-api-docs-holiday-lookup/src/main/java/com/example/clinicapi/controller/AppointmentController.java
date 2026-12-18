
package com.example.clinicapi.controller;

import com.example.clinicapi.dto.AppointmentRequest;
import com.example.clinicapi.dto.AppointmentResponse;
import com.example.clinicapi.service.AppointmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/appointments")
@Tag(name = "Appointments",
        description = "Appointment management endpoints")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(
            AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Create an appointment",
            description = """
                    Creates an appointment after validating the request.
                    Appointments on Indian nationwide public holidays
                    are rejected.
                    """,
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    description = "Appointment details",
                    content = @Content(
                            examples = @ExampleObject(
                                    value = """
                                            {
                                              "patientName": "Rahul Sharma",
                                              "appointmentDate": "2027-01-27",
                                              "appointmentTime": "10:30:00"
                                            }
                                            """)
                    )
            ),
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Appointment created",
                            content = @Content(
                                    schema = @Schema(
                                            implementation =
                                                    AppointmentResponse.class),
                                    examples = @ExampleObject(
                                            value = """
                                                    {
                                                      "id": "f47ac10b-58cc-4372-a567-0e02b2c3d479",
                                                      "patientName": "Rahul Sharma",
                                                      "appointmentDate": "2027-01-27",
                                                      "appointmentTime": "10:30:00",
                                                      "status": "CONFIRMED"
                                                    }
                                                    """)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Invalid appointment request"
                    ),
                    @ApiResponse(
                            responseCode = "409",
                            description = "Appointment date is a public holiday"
                    ),
                    @ApiResponse(
                            responseCode = "502",
                            description = "Holiday provider unavailable"
                    )
            }
    )
    public AppointmentResponse createAppointment(
            @Valid @RequestBody AppointmentRequest request) {

        return appointmentService.createAppointment(request);
    }

    @GetMapping
    @Operation(
            summary = "Get all appointments",
            description = "Returns all appointments stored in the application.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Appointments retrieved",
                            content = @Content(
                                    examples = @ExampleObject(
                                            value = """
                                                    [
                                                      {
                                                        "id": "f47ac10b-58cc-4372-a567-0e02b2c3d479",
                                                        "patientName": "Rahul Sharma",
                                                        "appointmentDate": "2027-01-27",
                                                        "appointmentTime": "10:30:00",
                                                        "status": "CONFIRMED"
                                                      }
                                                    ]
                                                    """)
                            )
                    )
            }
    )
    public List<AppointmentResponse> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get appointment by ID",
            description = "Returns an appointment matching the supplied UUID.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Appointment found",
                            content = @Content(
                                    schema = @Schema(
                                            implementation =
                                                    AppointmentResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Appointment not found"
                    )
            }
    )
    public AppointmentResponse getAppointment(
            @PathVariable UUID id) {

        return appointmentService.getAppointment(id);
    }
}
