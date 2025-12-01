package com.example.serviceb;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;


@FeignClient(name = "servicea")
public interface ServiceaRestController {
    @GetMapping("api/servicea/helloWorld")
    ResponseEntity<ServiceResponse> getHelloWorld();
}
