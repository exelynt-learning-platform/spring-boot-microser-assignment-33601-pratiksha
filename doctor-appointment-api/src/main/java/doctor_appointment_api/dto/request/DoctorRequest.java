
package doctor_appointment_api.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DoctorRequest(

        @NotBlank(message = "Doctor name is required")
        @Size(max = 100)
        String name,

        @NotBlank(message = "Specialization is required")
        @Size(max = 100)
        String specialization,

        @NotBlank(message = "Email is required")
        @Email(message = "Enter a valid email")
        String email,

        @Size(max = 20)
        String phone

) {
}
