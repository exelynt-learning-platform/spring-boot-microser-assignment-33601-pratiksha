
package doctor_appointment_api.service;

import doctor_appointment_api.dto.request.DoctorRequest;
import doctor_appointment_api.dto.response.DoctorResponse;
import doctor_appointment_api.entity.Doctor;
import doctor_appointment_api.exception.ResourceNotFoundException;
import doctor_appointment_api.mapper.DoctorMapper;
import doctor_appointment_api.repository.DoctorRepository;

import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final DoctorMapper doctorMapper;

    public DoctorService(
            DoctorRepository doctorRepository,
            DoctorMapper doctorMapper) {
        this.doctorRepository = doctorRepository;
        this.doctorMapper = doctorMapper;
    }

    public DoctorResponse createDoctor(DoctorRequest request) {
        Doctor doctor = doctorMapper.toEntity(request);
        Doctor savedDoctor = doctorRepository.save(doctor);
        return doctorMapper.toResponse(savedDoctor);
    }

    @Transactional(readOnly = true)
    public DoctorResponse getDoctorById(Long id) {
        Doctor doctor = findDoctor(id);
        return doctorMapper.toResponse(doctor);
    }

    public DoctorResponse updateDoctor(Long id, DoctorRequest request) {
        Doctor doctor = findDoctor(id);

        doctorMapper.updateEntity(request, doctor);

        Doctor updatedDoctor = doctorRepository.save(doctor);
        return doctorMapper.toResponse(updatedDoctor);
    }

    public void deleteDoctor(Long id) {
        Doctor doctor = findDoctor(id);
        doctorRepository.delete(doctor);
    }

    @Transactional(readOnly = true)
    public Page<DoctorResponse> getAllDoctors(
            String name,
            String specialization,
            int page,
            int size,
            String sortBy,
            String direction) {

        validatePagination(page, size);

        if (!java.util.Set.of(
                "id", "name", "specialization", "email"
        ).contains(sortBy)) {
            throw new IllegalArgumentException("Invalid doctor sort field");
        }

        Sort.Direction sortDirection =
                Sort.Direction.fromString(direction);

        Pageable pageable = PageRequest.of(
                page, size, Sort.by(sortDirection, sortBy));

        Specification<Doctor> specification =
                Specification.where((Specification<Doctor>) null);

        if (name != null && !name.isBlank()) {
            specification = specification.and(
                    (root, query, cb) ->
                            cb.like(
                                    cb.lower(root.get("name")),
                                    "%" + name.toLowerCase() + "%"
                            )
            );
        }

        if (specialization != null && !specialization.isBlank()) {
            specification = specification.and(
                    (root, query, cb) ->
                            cb.equal(
                                    cb.lower(root.get("specialization")),
                                    specialization.toLowerCase()
                            )
            );
        }

        return doctorRepository.findAll(specification, pageable)
                .map(doctorMapper::toResponse);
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
