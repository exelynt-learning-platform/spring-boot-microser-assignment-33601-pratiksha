
package com.example.clinicapi.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = AppointmentSlotValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidAppointmentSlot {

    String message() default
            "Appointment must be on a weekday between 09:00 and 16:30 at 30-minute intervals";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
