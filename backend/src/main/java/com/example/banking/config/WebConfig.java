package com.example.banking.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final AuthGuard authGuard;

    public WebConfig(AuthGuard authGuard) {
        this.authGuard = authGuard;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authGuard).excludePathPatterns("/accounts/create-account", "/accounts/login", "/health/**", "/error");
    }
}