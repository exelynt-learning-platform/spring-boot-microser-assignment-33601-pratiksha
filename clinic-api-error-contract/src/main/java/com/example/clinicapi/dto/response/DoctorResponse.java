
package com.example.clinicapi.dto.response;

public record DoctorResponse(
        Long id,
        String name,
        String specialization,
        String email
) {
}
