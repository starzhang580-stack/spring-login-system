package com.example.loginsystem.ocr.config;

import net.sourceforge.tess4j.Tesseract;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;

@Configuration
public class TesseractConfig {

    @Bean
    public Tesseract tesseract(TesseractProperties properties) {
        Tesseract tesseract = new Tesseract();
        if (StringUtils.hasText(properties.getDatapath())) {
            tesseract.setDatapath(properties.getDatapath());
        }
        tesseract.setLanguage(properties.getLanguage());
        return tesseract;
    }
}
