package com.finalprojem.GeziRehberi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry; // Bu yeni eklendi
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // "/" yazınca index.html açılması için
        registry.addViewController("/").setViewName("forward:/index.html");
        // "/login" yazınca login.html açılması için
        registry.addViewController("/login").setViewName("forward:/login.html");
        // İstersen diğerleri için de ekleyebilirsin:
        registry.addViewController("/register").setViewName("forward:/register.html");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/images/**")
                .addResourceLocations("file:uploads/");
    }
    
    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}