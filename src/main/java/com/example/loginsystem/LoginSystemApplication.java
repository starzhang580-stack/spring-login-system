package com.example.loginsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import com.example.loginsystem.ocr.config.TesseractProperties;

@SpringBootApplication
@EnableConfigurationProperties(TesseractProperties.class)
public class LoginSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(LoginSystemApplication.class, args);
    }
}
