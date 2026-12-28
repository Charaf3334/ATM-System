package com.example.banking.config;

import com.example.banking.service.JwtService;
import com.example.banking.service.ResponseService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import tools.jackson.databind.ObjectMapper;

@Component
public class AuthGuard implements HandlerInterceptor {

    private final JwtService jwt;
    private final ResponseService responses;
    private final ObjectMapper mapper;

    public AuthGuard(JwtService jwt, ResponseService responses, ObjectMapper mapper) {
        this.jwt = jwt;
        this.responses = responses;
        this.mapper = mapper;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
		if ("OPTIONS".equalsIgnoreCase(request.getMethod()))
			return true;
        String header = request.getHeader("Authorization");
        try 
		{
            if (header != null && header.startsWith("Bearer ")) 
			{
                String accountId = this.jwt.decodeToken(header.substring(7));
                request.setAttribute("accountId", UUID.fromString(accountId));
                return true;
            }
        } 
		catch (Exception e) 
		{
            
        }
        var error = responses.json(HttpStatus.UNAUTHORIZED, false, Map.of("message", "Unauthorized or expired session"));
        response.setStatus(error.getStatusCode().value());
        response.setContentType("application/json");
        mapper.writeValue(response.getWriter(), error.getBody());
        return false;
    }
}