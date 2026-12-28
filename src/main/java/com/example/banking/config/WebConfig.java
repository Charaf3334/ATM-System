package com.example.banking.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final AuthGuard authGuard;
	private final String frontendUrl;

    public WebConfig(AuthGuard authGuard, @Value("${app.frontend.url}") String frontendUrl) {
        this.authGuard = authGuard;
		this.frontendUrl = frontendUrl;
    }

	@Override
	public void addCorsMappings(CorsRegistry registry) {
		registry.addMapping("/**").allowedOrigins(this.frontendUrl).allowedMethods("GET", "POST");
	}

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authGuard).excludePathPatterns("/accounts/create-account", "/accounts/login", "/health/**", "/error", "/docs", "/swagger-ui/**", "/v3/api-docs/**");
    }
}