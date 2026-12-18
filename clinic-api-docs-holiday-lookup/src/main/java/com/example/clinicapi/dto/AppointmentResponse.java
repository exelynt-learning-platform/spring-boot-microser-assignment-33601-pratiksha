
package com.example.clinicapi.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public record AppointmentResponse(
        UUID id,
        String patientName,
        LocalDate appointmentDate,
        LocalTime appointmentTime,
        String status
) {
}
