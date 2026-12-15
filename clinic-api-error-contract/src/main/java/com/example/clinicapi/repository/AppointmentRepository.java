
package com.example.clinicapi.repository;

import com.example.clinicapi.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    boolean existsByDoctor_IdAndAppointmentDateTime(
            Long doctorId,
            java.time.LocalDateTime appointmentDateTime
    );
}
