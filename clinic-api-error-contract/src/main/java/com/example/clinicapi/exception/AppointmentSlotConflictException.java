
package com.example.clinicapi.exception;

public class AppointmentSlotConflictException extends RuntimeException {

    public AppointmentSlotConflictException(String message) {
        super(message);
    }
}
