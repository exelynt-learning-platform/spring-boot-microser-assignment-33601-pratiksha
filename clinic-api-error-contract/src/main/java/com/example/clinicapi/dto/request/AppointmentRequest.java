
package com.example.clinicapi.dto.request;

import com.example.clinicapi.validation.ValidAppointmentSlot;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDateTime;

public record AppointmentRequest(

        @NotBlank(message = "Patient name is required")
        String patientName,

        @NotBlank(message = "Patient email is required")
        @Email(message = "Enter a valid patient email")
        String patientEmail,

        @NotNull(message = "Appointment date and time are required")
        @Future(message = "Appointment date must be in the future")
        @ValidAppointmentSlot
        LocalDateTime appointmentDateTime,

        @NotNull(message = "Doctor ID is required")
        @Positive(message = "Doctor ID must be positive")
        Long doctorId
) {
}
