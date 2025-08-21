package com.muraliborra.amazon_ecommerce.exception;

import com.muraliborra.amazon_ecommerce.dto.common.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.ConstraintViolationException;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ApiError handleNotFound(NotFoundException ex) {
        return ApiError.of(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(ConflictException.class)
    public ApiError handleConflict(ConflictException ex) {
        return ApiError.of(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiError handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errs = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .collect(Collectors.toMap(FieldError::getField, FieldError::getDefaultMessage, (a,b)->a));
        return ApiError.of(HttpStatus.BAD_REQUEST, "Validation failed").withValidationErrors(errs);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ApiError handleConstraint(ConstraintViolationException ex) {
        Map<String, String> errs = ex.getConstraintViolations()
                .stream()
                .collect(Collectors.toMap(v -> v.getPropertyPath().toString(), v -> v.getMessage(), (a,b)->a));
        return ApiError.of(HttpStatus.BAD_REQUEST, "Invalid request").withValidationErrors(errs);
    }

    @ExceptionHandler(Exception.class)
    public ApiError handleGeneric(Exception ex) {
        return ApiError.of(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
    }
}
