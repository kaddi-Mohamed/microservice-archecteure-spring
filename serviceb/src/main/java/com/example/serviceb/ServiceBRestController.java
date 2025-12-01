package com.example.serviceb;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
@RefreshScope
public class ServiceBRestController {
    @Value("${message}")
    private String message ;
//    private final DiscoveryClient discoveryClient;
//    private final RestClient restClient;
//
//    public ServiceBRestController(DiscoveryClient discoveryClient, RestClient.Builder restClientBuilder) {
//        this.discoveryClient = discoveryClient;
//        restClient = restClientBuilder.build();
//    }
//
//    @GetMapping("/helloEureka")
//
//    public String helloEurika() {
//            ServiceInstance serviceInstance = discoveryClient.getInstances("servicea").get(0) ;
//            String serviceaResponse = restClient.get()
//                    .uri(serviceInstance.getUri()+"/helloWorld")
//                    .retrieve()
//                    .body(String.class);
//            return serviceaResponse;
//    }
    private final ServiceaRestController serviceaRestController ;
    public ServiceBRestController(ServiceaRestController serviceaRestController) {
        this.serviceaRestController = serviceaRestController;
    }


    @GetMapping("/helloEureka")
    public ResponseEntity<ServiceResponse> helloEurika() {
//         var response =
//         response.getBody().setServiceName("Eureka");
//        System.out.println(response.getBody().toString());
        return serviceaRestController.getHelloWorld();
    }

    @GetMapping("/config")
    public String getMessage(){
        return this.message;
    }


}
