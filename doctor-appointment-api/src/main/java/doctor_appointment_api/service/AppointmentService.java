
package doctor_appointment_api.service;

import doctor_appointment_api.dto.request.AppointmentRequest;
import doctor_appointment_api.dto.response.AppointmentResponse;
import doctor_appointment_api.entity.Appointment;
import doctor_appointment_api.entity.Doctor;
import doctor_appointment_api.enums.AppointmentStatus;
import doctor_appointment_api.exception.ResourceNotFoundException;
import doctor_appointment_api.mapper.AppointmentMapper;
import doctor_appointment_api.repository.AppointmentRepository;
import doctor_appointment_api.repository.DoctorRepository;

import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentMapper appointmentMapper;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            DoctorRepository doctorRepository,
            AppointmentMapper appointmentMapper) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.appointmentMapper = appointmentMapper;
    }

    public AppointmentResponse createAppointment(
            AppointmentRequest request) {

        Doctor doctor = findDoctor(request.doctorId());

        Appointment appointment = appointmentMapper.toEntity(request);
        appointment.setDoctor(doctor);

        Appointment savedAppointment =
                appointmentRepository.save(appointment);

        return appointmentMapper.toResponse(savedAppointment);
    }

    @Transactional(readOnly = true)
    public AppointmentResponse getAppointmentById(Long id) {
        Appointment appointment = findAppointment(id);
        return appointmentMapper.toResponse(appointment);
    }

    public AppointmentResponse updateAppointment(
            Long id,
            AppointmentRequest request) {

        Appointment appointment = findAppointment(id);
        Doctor doctor = findDoctor(request.doctorId());

        appointmentMapper.updateEntity(request, appointment);
        appointment.setDoctor(doctor);

        Appointment updatedAppointment =
                appointmentRepository.save(appointment);

        return appointmentMapper.toResponse(updatedAppointment);
    }

    public void deleteAppointment(Long id) {
        Appointment appointment = findAppointment(id);
        appointmentRepository.delete(appointment);
    }

    @Transactional(readOnly = true)
    public Page<AppointmentResponse> getAllAppointments(
            String patientName,
            AppointmentStatus status,
            Long doctorId,
            int page,
            int size,
            String sortBy,
            String direction) {

        validatePagination(page, size);

        if (!java.util.Set.of(
                "id", "patientName", "appointmentDateTime", "status"
        ).contains(sortBy)) {
            throw new IllegalArgumentException(
                    "Invalid appointment sort field");
        }

        Sort.Direction sortDirection =
                Sort.Direction.fromString(direction);

        Pageable pageable = PageRequest.of(
                page, size, Sort.by(sortDirection, sortBy));

        Specification<Appointment> specification =
                Specification.where((Specification<Appointment>) null);

        if (patientName != null && !patientName.isBlank()) {
            specification = specification.and(
                    (root, query, cb) ->
                            cb.like(
                                    cb.lower(root.get("patientName")),
                                    "%" + patientName.toLowerCase() + "%"
                            )
            );
        }

        if (status != null) {
            specification = specification.and(
                    (root, query, cb) ->
                            cb.equal(root.get("status"), status)
            );
        }

        if (doctorId != null) {
            specification = specification.and(
                    (root, query, cb) ->
                            cb.equal(root.get("doctor").get("id"), doctorId)
            );
        }

        return appointmentRepository
                .findAll(specification, pageable)
                .map(appointmentMapper::toResponse);
    }

    private Appointment findAppointment(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Appointment not found with ID: " + id));
    }

    private Doctor findDoctor(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Doctor not found with ID: " + id));
    }

    private void validatePagination(int page, int size) {
        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Page must be 0 or greater and size must be between 1 and 100");
        }
    }
}
