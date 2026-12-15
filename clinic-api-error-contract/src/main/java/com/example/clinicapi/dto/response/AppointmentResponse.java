
package com.example.clinicapi.dto.response;

import java.time.LocalDateTime;

public record AppointmentResponse(
        Long id,
        String patientName,
        String patientEmail,
        LocalDateTime appointmentDateTime,
        Long doctorId,
        String doctorName
) {
}
