package com.paya.EncouragementService.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

// این کلاس به‌منظور مدیریت استثناهای مختلف برای درخواست‌های HTTP طراحی شده است
@RestControllerAdvice
public class GlobalExceptionHandler {

    // مدیریت استثناءهای غیرمجاز (مثل ورودی‌های اشتباه)
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> handleIllegalArgumentException(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
    }

    // مدیریت استثناءهای عمومی و سرور (برای مواردی که خطای غیرمنتظره در سرور رخ دهد)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGenericException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "خطای سرور رخ داده است."));
    }

    // مدیریت استثناء برای زمانی که دلیل با شرح خاص پیدا نمی‌شود
    @ExceptionHandler(ReasonNotFoundException.class)
    public ResponseEntity<?> handleReasonNotFoundException(ReasonNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "دلیل با شرح '" + ex.getDescription() + "' پیدا نشد."));
    }
}
