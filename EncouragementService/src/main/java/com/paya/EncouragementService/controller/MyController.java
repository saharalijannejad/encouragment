package com.paya.EncouragementService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@RestController
public class MyController {

    @Autowired
    private MessageSource messageSource;



    @GetMapping("/welcome")
    public String getWelcomeMessage(@RequestParam(defaultValue = "en") String lang) {
        Locale locale = Locale.forLanguageTag(lang); // ساخت Locale از lang
        return messageSource.getMessage("welcome.message", null, locale);
    }
}
