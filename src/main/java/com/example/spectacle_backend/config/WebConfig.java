package com.example.spectacle_backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addFormatters(FormatterRegistry registry) {
        // Converter pour LocalDate
        registry.addConverter(new Converter<String, LocalDate>() {
            @Override
            public LocalDate convert(String source) {
                if (source == null || source.trim().isEmpty()) {
                    return null;
                }
                try {
                    return LocalDate.parse(source, DateTimeFormatter.ISO_LOCAL_DATE);
                } catch (Exception e) {
                    throw new IllegalArgumentException("Format de date invalide: " + source + ". Utilisez YYYY-MM-DD.");
                }
            }
        });

        // Converter pour LocalTime
        registry.addConverter(new Converter<String, LocalTime>() {
            @Override
            public LocalTime convert(String source) {
                if (source == null || source.trim().isEmpty()) {
                    return null;
                }
                try {
                    return LocalTime.parse(source, DateTimeFormatter.ISO_LOCAL_TIME);
                } catch (Exception e) {
                    throw new IllegalArgumentException("Format d'heure invalide: " + source + ". Utilisez HH:mm ou HH:mm:ss.");
                }
            }
        });
    }
}