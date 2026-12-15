
package doctor_appointment_api.mapper;

import doctor_appointment_api.dto.request.AppointmentRequest;
import doctor_appointment_api.dto.response.AppointmentResponse;
import doctor_appointment_api.entity.Appointment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {

    @Mapping(target = "doctor", ignore = true)
    Appointment toEntity(AppointmentRequest request);

    @Mapping(target = "doctorId", source = "doctor.id")
    @Mapping(target = "doctorName", source = "doctor.name")
    AppointmentResponse toResponse(Appointment appointment);

    @Mapping(target = "doctor", ignore = true)
    void updateEntity(
            AppointmentRequest request,
            @MappingTarget Appointment appointment
    );
}
