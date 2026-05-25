package com.example.loginsystem.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 全局跨域配置，支持 Web 前端与微信小程序 wx.request 调用。
 * 小程序还需在微信公众平台配置 request 合法域名。
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    private static CorsConfiguration buildCorsConfiguration() {
        CorsConfiguration config = new CorsConfiguration();
        // 允许所有来源（含小程序、H5、本地开发）
        config.addAllowedOriginPattern("*");
        // GET / POST；OPTIONS 用于浏览器预检，必须保留
        config.addAllowedMethod("GET");
        config.addAllowedMethod("POST");
        config.addAllowedMethod("OPTIONS");
        config.addAllowedHeader("*");
        config.addExposedHeader("Authorization");
        config.addExposedHeader("Content-Type");
        config.setAllowCredentials(true);
        config.setMaxAge(3600L);
        return config;
    }

    /** 全局 CorsFilter，优先级高于拦截器，确保预检 OPTIONS 直接通过 */
    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", buildCorsConfiguration());
        return new CorsFilter(source);
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "OPTIONS")
                .allowedHeaders("*")
                .exposedHeaders("Authorization", "Content-Type")
                .allowCredentials(true)
                .maxAge(3600);
    }
}
