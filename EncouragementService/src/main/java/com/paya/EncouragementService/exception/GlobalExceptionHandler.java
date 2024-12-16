package com.paya.EncouragementService.exception;

import com.paya.EncouragementService.controller.ErrorResponse;
import jakarta.validation.ValidationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // مدیریت استثناءهای غیرمجاز (مثل ورودی‌های اشتباه)
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex) {
        logger.error("IllegalArgumentException occurred: {}", ex.getMessage());
        return ResponseEntity.badRequest().body(new ErrorResponse(
                "INVALID_ARGUMENT",
                ex.getMessage()
        ));
    }

    // مدیریت استثناءهای عمومی و سرور
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        logger.error("Generic exception occurred: {}", ex.getMessage(), ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ErrorResponse(
                "INTERNAL_SERVER_ERROR",
                "خطای سرور رخ داده است."
        ));
    }

    // مدیریت استثناء برای زمانی که دلیل با شرح خاص پیدا نمی‌شود
    @ExceptionHandler(ReasonNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleReasonNotFoundException(ReasonNotFoundException ex) {
        logger.warn("ReasonNotFoundException: Description '{}' not found.", ex.getDescription());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse(
                "REASON_NOT_FOUND",
                "دلیل با شرح '" + ex.getDescription() + "' پیدا نشد."
        ));
    }

    // مدیریت استثناء‌های Validation
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(ValidationException ex) {
        logger.warn("ValidationException occurred: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(new ErrorResponse(
                "VALIDATION_ERROR",
                ex.getMessage()
        ));
    }
}