
package com.example.clinicapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.RestClientException;

import java.net.URI;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PublicHolidayException.class)
    public ProblemDetail handlePublicHoliday(
            PublicHolidayException exception) {

        return createProblem(
                HttpStatus.CONFLICT,
                "PUBLIC_HOLIDAY",
                exception.getMessage());
    }

    @ExceptionHandler(AppointmentNotFoundException.class)
    public ProblemDetail handleNotFound(
            AppointmentNotFoundException exception) {

        return createProblem(
                HttpStatus.NOT_FOUND,
                "APPOINTMENT_NOT_FOUND",
                exception.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(
            MethodArgumentNotValidException exception) {

        String message = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error ->
                        error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        return createProblem(
                HttpStatus.BAD_REQUEST,
                "VALIDATION_ERROR",
                message);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail handleBadRequest(
            IllegalArgumentException exception) {

        return createProblem(
                HttpStatus.BAD_REQUEST,
                "INVALID_REQUEST",
                exception.getMessage());
    }

    @ExceptionHandler(RestClientException.class)
    public ProblemDetail handleHolidayApiError(
            RestClientException exception) {

        return createProblem(
                HttpStatus.BAD_GATEWAY,
                "HOLIDAY_PROVIDER_ERROR",
                "Unable to retrieve public holidays from the external provider.");
    }

    private ProblemDetail createProblem(
            HttpStatus status,
            String code,
            String detail) {

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                status, detail);

        problem.setTitle(status.getReasonPhrase());
        problem.setType(URI.create(
                "https://example.com/problems/" + code.toLowerCase()));

        problem.setProperty("errorCode", code);

        return problem;
    }
}
