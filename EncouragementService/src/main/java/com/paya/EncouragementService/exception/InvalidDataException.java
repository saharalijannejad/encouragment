package com.paya.EncouragementService.exception;

import java.util.Map;

public class InvalidDataException extends RuntimeException {
    private final Map<String, String> errorDetails;

    public InvalidDataException(Map<String, String> errorDetails) {
        super("Invalid data encountered.");
        this.errorDetails = errorDetails;
    }

    public Map<String, String> getErrorDetails() {
        return errorDetails;
    }
}
