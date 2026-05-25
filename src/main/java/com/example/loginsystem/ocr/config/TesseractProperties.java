package com.example.loginsystem.ocr.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "tesseract")
public class TesseractProperties {

    /** tessdata 目录路径，留空则使用环境变量 TESSDATA_PREFIX */
    private String datapath = "";

    /** 识别语言，如 chi_sim+eng */
    private String language = "chi_sim+eng";

    public String getDatapath() {
        return datapath;
    }

    public void setDatapath(String datapath) {
        this.datapath = datapath;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}
