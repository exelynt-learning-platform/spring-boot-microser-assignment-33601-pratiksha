
package com.example.clinicapi.service;

import com.example.clinicapi.dto.request.DoctorRequest;
import com.example.clinicapi.dto.response.DoctorResponse;
import com.example.clinicapi.entity.Doctor;
import com.example.clinicapi.exception.ResourceNotFoundException;
import com.example.clinicapi.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public DoctorResponse createDoctor(DoctorRequest request) {
        Doctor doctor = new Doctor(
                request.name(),
                request.specialization(),
                request.email()
        );

        return toResponse(doctorRepository.save(doctor));
    }

    public List<DoctorResponse> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public DoctorResponse getDoctorById(Long id) {
        return toResponse(findDoctor(id));
    }

    public DoctorResponse updateDoctor(Long id, DoctorRequest request) {
        Doctor doctor = findDoctor(id);

        doctor.setName(request.name());
        doctor.setSpecialization(request.specialization());
        doctor.setEmail(request.email());

        return toResponse(doctorRepository.save(doctor));
    }

    public void deleteDoctor(Long id) {
        Doctor doctor = findDoctor(id);
        doctorRepository.delete(doctor);
    }

    private Doctor findDoctor(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "DOCTOR_NOT_FOUND",
                        "Doctor not found with ID: " + id
                ));
    }

    private DoctorResponse toResponse(Doctor doctor) {
        return new DoctorResponse(
                doctor.getId(),
                doctor.getName(),
                doctor.getSpecialization(),
                doctor.getEmail()
        );
    }
}
