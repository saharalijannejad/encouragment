package com.paya.EncouragementService.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://10.16.113.31:5174")
                .allowedMethods("GET", "POST", "PUT", "DELETE","OPTIONS", "PATCH")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}

