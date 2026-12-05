package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Configuration
public class AppConfig {

    @Bean
    public DateTimeFormatter newsDateFormatter() {
        return DateTimeFormatter.ofPattern("dd.MM.yyyy");
    }

    @Bean
    @Scope("prototype")
    public String requestTraceToken() {
        return "REQ-" + UUID.randomUUID().toString().substring(0, 8) + " @ " + LocalDateTime.now().toLocalTime();
    }
}