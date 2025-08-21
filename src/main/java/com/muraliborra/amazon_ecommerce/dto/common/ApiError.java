package com.muraliborra.amazon_ecommerce.dto.common;

import org.springframework.http.HttpStatus;

import java.time.Instant;
import java.util.Map;

/**
 * Standard error payload returned by controllers.
 */
public class ApiError {
    private int status;                 // 400, 404, 500...
    private String error;               // "Bad Request", "Not Found"...
    private String message;             // human-friendly message
    private Instant timestamp;          // when it happened
    private Map<String, String> validationErrors; // optional: field -> message

    public ApiError(int status, String error, String message, Instant timestamp) {
        this.status = status;
        this.error = error;
        this.message = message;
        this.timestamp = timestamp;
    }

    /** Common factory: builds from HttpStatus and message, timestamp = now */
    public static ApiError of(HttpStatus status, String message) {
        return new ApiError(status.value(), status.getReasonPhrase(), message, Instant.now());
    }

    /** Factory with explicit timestamp */
    public static ApiError of(HttpStatus status, String message, Instant timestamp) {
        return new ApiError(status.value(), status.getReasonPhrase(), message, timestamp);
    }

    /** Attach validation errors (optional chaining) */
    public ApiError withValidationErrors(Map<String, String> validationErrors) {
        this.validationErrors = validationErrors;
        return this;
    }

    // getters & setters (generate in Eclipse or add Lombok @Getter/@Setter)
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
    public Map<String, String> getValidationErrors() { return validationErrors; }
    public void setValidationErrors(Map<String, String> validationErrors) { this.validationErrors = validationErrors; }
}
