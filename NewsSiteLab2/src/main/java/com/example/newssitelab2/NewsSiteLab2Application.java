package com.example.newssitelab2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
        "com.example.newssitelab2",
        "config",
        "controller",
        "model",
        "repository",
        "service"
})
public class NewsSiteLab2Application {

    public static void main(String[] args) {
        SpringApplication.run(NewsSiteLab2Application.class, args);
    }
}