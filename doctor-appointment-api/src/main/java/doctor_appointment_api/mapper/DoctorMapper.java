
package doctor_appointment_api.mapper;

import doctor_appointment_api.dto.request.DoctorRequest;
import doctor_appointment_api.dto.response.DoctorResponse;
import doctor_appointment_api.entity.Doctor;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DoctorMapper {

    Doctor toEntity(DoctorRequest request);

    DoctorResponse toResponse(Doctor doctor);

    void updateEntity(DoctorRequest request, @MappingTarget Doctor doctor);
}
