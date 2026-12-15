
package doctor_appointment_api.dto.request;

import doctor_appointment_api.enums.AppointmentStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record AppointmentRequest(

        @NotBlank(message = "Patient name is required")
        @Size(max = 100)
        String patientName,

        @NotBlank(message = "Patient email is required")
        @Email(message = "Enter a valid patient email")
        String patientEmail,

        @NotNull(message = "Appointment date and time are required")
        @Future(message = "Appointment date must be in the future")
        LocalDateTime appointmentDateTime,

        @NotNull(message = "Appointment status is required")
        AppointmentStatus status,

        @NotNull(message = "Doctor ID is required")
        Long doctorId

) {
}
