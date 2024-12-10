package com.paya.EncouragementService.exception;

import jakarta.validation.ValidationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // مدیریت استثناءهای غیرمجاز (مثل ورودی‌های اشتباه)
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> handleIllegalArgumentException(IllegalArgumentException ex) {
        logger.error("IllegalArgumentException occurred: {}", ex.getMessage());
        return ResponseEntity.badRequest().body(Map.of(
                "error", ex.getMessage(),
                "status", HttpStatus.BAD_REQUEST.value()
        ));
    }

    // مدیریت استثناءهای عمومی و سرور
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGenericException(Exception ex) {
        logger.error("Generic exception occurred: {}", ex.getMessage(), ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "error", "خطای سرور رخ داده است.",
                "status", HttpStatus.INTERNAL_SERVER_ERROR.value()
        ));
    }

    // مدیریت استثناء برای زمانی که دلیل با شرح خاص پیدا نمی‌شود
    @ExceptionHandler(ReasonNotFoundException.class)
    public ResponseEntity<?> handleReasonNotFoundException(ReasonNotFoundException ex) {
        logger.warn("ReasonNotFoundException: Description '{}' not found.", ex.getDescription());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                "error", "دلیل با شرح '" + ex.getDescription() + "' پیدا نشد.",
                "status", HttpStatus.NOT_FOUND.value()
        ));
    }

    // مدیریت استثناء‌های Validation
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<?> handleValidationException(ValidationException ex) {
        logger.warn("ValidationException occurred: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(Map.of(
                "error", ex.getMessage(),
                "status", HttpStatus.UNPROCESSABLE_ENTITY.value()
        ));
    }
}
