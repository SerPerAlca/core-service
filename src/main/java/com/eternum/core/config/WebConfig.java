package com.eternum.core.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:8080")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String rootStaticPath;

        try {

            File staticDirectory = new File("static");

            if (!staticDirectory.exists()) {
                staticDirectory = new File("../static");
            }

            rootStaticPath = staticDirectory.getCanonicalFile().toURI().toString();
        } catch (Exception e) {
            rootStaticPath = "file:./static/";
        }

        registry.addResourceHandler("/static/**")
                .addResourceLocations(rootStaticPath);
    }
}
