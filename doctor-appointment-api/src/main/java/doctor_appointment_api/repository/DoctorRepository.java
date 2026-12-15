
package doctor_appointment_api.repository;

import doctor_appointment_api.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface DoctorRepository extends
        JpaRepository<Doctor, Long>,
        JpaSpecificationExecutor<Doctor> {

    boolean existsByEmail(String email);
}
