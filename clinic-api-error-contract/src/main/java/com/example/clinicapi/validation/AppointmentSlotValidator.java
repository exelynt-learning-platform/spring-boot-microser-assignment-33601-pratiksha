
package com.example.clinicapi.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class AppointmentSlotValidator
        implements ConstraintValidator<ValidAppointmentSlot, LocalDateTime> {

    private static final LocalTime OPENING_TIME = LocalTime.of(9, 0);
    private static final LocalTime LAST_SLOT = LocalTime.of(16, 30);

    @Override
    public boolean isValid(
            LocalDateTime appointmentDateTime,
            ConstraintValidatorContext context) {

        if (appointmentDateTime == null) {
            return true;
        }

        DayOfWeek day = appointmentDateTime.getDayOfWeek();
        LocalTime time = appointmentDateTime.toLocalTime();

        boolean weekday =
                day != DayOfWeek.SATURDAY &&
                        day != DayOfWeek.SUNDAY;

        boolean validTime =
                !time.isBefore(OPENING_TIME) &&
                        !time.isAfter(LAST_SLOT);

        boolean validMinutes =
                time.getMinute() == 0 ||
                        time.getMinute() == 30;

        boolean validSeconds =
                time.getSecond() == 0 &&
                        time.getNano() == 0;

        return weekday && validTime && validMinutes && validSeconds;
    }
}
