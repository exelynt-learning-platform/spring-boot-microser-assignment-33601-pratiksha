
package com.example.clinicapi.service;

import com.example.clinicapi.dto.request.AppointmentRequest;
import com.example.clinicapi.dto.response.AppointmentResponse;
import com.example.clinicapi.entity.Appointment;
import com.example.clinicapi.entity.Doctor;
import com.example.clinicapi.exception.AppointmentSlotConflictException;
import com.example.clinicapi.exception.ResourceNotFoundException;
import com.example.clinicapi.repository.AppointmentRepository;
import com.example.clinicapi.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            DoctorRepository doctorRepository
    ) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
    }

    public AppointmentResponse createAppointment(AppointmentRequest request) {

        Doctor doctor = findDoctor(request.doctorId());

        boolean alreadyBooked =
                appointmentRepository.existsByDoctor_IdAndAppointmentDateTime(
                        doctor.getId(),
                        request.appointmentDateTime()
                );

        if (alreadyBooked) {
            throw new AppointmentSlotConflictException(
                    "This doctor already has an appointment at the selected time"
            );
        }

        Appointment appointment = new Appointment();
        appointment.setPatientName(request.patientName());
        appointment.setPatientEmail(request.patientEmail());
        appointment.setAppointmentDateTime(request.appointmentDateTime());
        appointment.setDoctor(doctor);

        return toResponse(appointmentRepository.save(appointment));
    }

    public List<AppointmentResponse> getAllAppointments() {
        return appointmentRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public AppointmentResponse getAppointmentById(Long id) {
        return toResponse(findAppointment(id));
    }

    public AppointmentResponse updateAppointment(
            Long id,
            AppointmentRequest request
    ) {
        Appointment appointment = findAppointment(id);
        Doctor doctor = findDoctor(request.doctorId());

        boolean alreadyBooked =
                appointmentRepository.existsByDoctor_IdAndAppointmentDateTime(
                        doctor.getId(),
                        request.appointmentDateTime()
                );

        if (alreadyBooked) {
            boolean isSameAppointment =
                    appointment.getDoctor().getId().equals(doctor.getId())
                            && appointment.getAppointmentDateTime()
                            .equals(request.appointmentDateTime());

            if (!isSameAppointment) {
                throw new AppointmentSlotConflictException(
                        "This doctor already has an appointment at the selected time"
                );
            }
        }

        appointment.setPatientName(request.patientName());
        appointment.setPatientEmail(request.patientEmail());
        appointment.setAppointmentDateTime(request.appointmentDateTime());
        appointment.setDoctor(doctor);

        return toResponse(appointmentRepository.save(appointment));
    }

    public void deleteAppointment(Long id) {
        Appointment appointment = findAppointment(id);
        appointmentRepository.delete(appointment);
    }

    private Appointment findAppointment(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "APPOINTMENT_NOT_FOUND",
                        "Appointment not found with ID: " + id
                ));
    }

    private Doctor findDoctor(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "DOCTOR_NOT_FOUND",
                        "Doctor not found with ID: " + id
                ));
    }

    private AppointmentResponse toResponse(Appointment appointment) {
        return new AppointmentResponse(
                appointment.getId(),
                appointment.getPatientName(),
                appointment.getPatientEmail(),
                appointment.getAppointmentDateTime(),
                appointment.getDoctor().getId(),
                appointment.getDoctor().getName()
        );
    }
}
