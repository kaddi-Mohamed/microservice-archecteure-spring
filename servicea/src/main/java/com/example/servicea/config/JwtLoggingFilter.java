package com.example.servicea.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JwtLoggingFilter implements Filter {

    private static final Logger logger = LoggerFactory.getLogger(JwtLoggingFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;

        String authHeader = httpRequest.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            logger.info("=== JWT Token Received ===");
            logger.info("Token: {}", token);
            logger.info("Request URI: {}", httpRequest.getRequestURI());
            logger.info("Method: {}", httpRequest.getMethod());
            logger.info("=========================");
        } else {
            logger.warn("No Bearer token found for URI: {}", httpRequest.getRequestURI());
        }

        chain.doFilter(request, response);
    }
}