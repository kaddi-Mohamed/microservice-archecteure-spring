package com.example.servicea;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
public class ServiceARestController {

    @GetMapping("/helloWorld")
    public ResponseEntity<ServiceResponse> helloWorld() {
        ServiceResponse serviceResponse = new ServiceResponse();
        serviceResponse.setServiceName("Hello World");
        serviceResponse.setPort(8181L);
        serviceResponse.setMethodName("helloWorld");
        return ResponseEntity.ok(serviceResponse);
    }
    @GetMapping("/hello")
    public String hello() {
        return "Hello from service A";
    }


    @GetMapping("/me")
    public Map<String, Object> me(Authentication authentication) {
        JwtAuthenticationToken jwtAuth = (JwtAuthenticationToken) authentication;
        Jwt jwt = jwtAuth.getToken();

        Map<String, Object> user = new HashMap<>();
        user.put("username", jwt.getClaim("preferred_username"));
        user.put("email", jwt.getClaim("email"));
        user.put("name", jwt.getClaim("name"));
        user.put("roles", authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList()));

        return user;
    }
}
