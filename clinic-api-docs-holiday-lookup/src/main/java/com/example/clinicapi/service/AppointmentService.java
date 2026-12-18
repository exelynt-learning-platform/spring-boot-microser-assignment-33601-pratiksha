
package com.example.clinicapi.service;

import com.example.clinicapi.dto.AppointmentRequest;
import com.example.clinicapi.dto.AppointmentResponse;
import com.example.clinicapi.exception.PublicHolidayException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AppointmentService {

    private final HolidayService holidayService;

    private final ConcurrentHashMap<UUID, AppointmentResponse>
            appointments = new ConcurrentHashMap<>();

    public AppointmentService(HolidayService holidayService) {
        this.holidayService = holidayService;
    }

    public AppointmentResponse createAppointment(
            AppointmentRequest request) {

        LocalDate date = request.appointmentDate();

        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Appointment date cannot be in the past");
        }

        if (holidayService.isPublicHoliday(date)) {
            throw new PublicHolidayException(
                    "Appointments cannot be booked on public holidays: "
                            + date);
        }

        AppointmentResponse response = new AppointmentResponse(
                UUID.randomUUID(),
                request.patientName(),
                date,
                request.appointmentTime(),
                "CONFIRMED"
        );

        appointments.put(response.id(), response);

        return response;
    }

    public List<AppointmentResponse> getAllAppointments() {
        return appointments.values().stream().toList();
    }

    public AppointmentResponse getAppointment(UUID id) {
        AppointmentResponse response = appointments.get(id);

        if (response == null) {
            throw new AppointmentNotFoundException(
                    "Appointment not found: " + id);
        }

        return response;
    }
}
