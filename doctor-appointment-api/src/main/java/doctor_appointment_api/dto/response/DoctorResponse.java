
package doctor_appointment_api.dto.response;

public record DoctorResponse(
        Long id,
        String name,
        String specialization,
        String email,
        String phone
) {
}
