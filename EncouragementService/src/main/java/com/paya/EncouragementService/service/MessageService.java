package com.paya.EncouragementService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import java.util.Locale;


@Service
public class MessageService {

    @Autowired
    private MessageSource messageSource;

    // دریافت پیغام بر اساس key و زبان
    public String getMessage(String key, Locale locale) {
        return messageSource.getMessage(key, null, locale);
    }

    // دریافت پیغام‌های خطا به صورت key-value
    public String getErrorMessage(String errorKey, Locale locale) {
        return getMessage(errorKey, locale);
    }
}
