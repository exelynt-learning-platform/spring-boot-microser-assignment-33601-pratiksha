
package doctor_appointment_api.dto.response;

import doctor_appointment_api.enums.AppointmentStatus;

import java.time.LocalDateTime;

public record AppointmentResponse(
        Long id,
        String patientName,
        String patientEmail,
        LocalDateTime appointmentDateTime,
        AppointmentStatus status,
        Long doctorId,
        String doctorName
) {
}
