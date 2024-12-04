package com.paya.EncouragementService.exception;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Locale;

@ControllerAdvice
public class GlobalExceptionHandler {

    @Autowired
    private MessageSource messageSource;


    /**
     * Handle general exceptions
     */
  /*  @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralException(Exception ex, WebRequest request) {
        // استخراج Locale از درخواست
        Locale locale = request.getLocale();
        // پیام پیش‌فرض اگر کلید خاصی وجود ندارد
        String defaultErrorMessage = "خطای داخلی سرور رخ داده است.";
        String errorMessage = messageSource.getMessage("error.invalid_argument", null, defaultErrorMessage, locale);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMessage);
    }*/


    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex, Locale locale) {
        String localizedMessage = messageSource.getMessage("error.duplicate.title", null, locale);
        return ResponseEntity.status(HttpStatus.CONFLICT).body(localizedMessage);
    }


}
