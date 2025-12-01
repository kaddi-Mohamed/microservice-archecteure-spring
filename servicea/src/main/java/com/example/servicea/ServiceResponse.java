package com.example.servicea;

public class ServiceResponse {
    private String serviceName ;
    private String methodName ;
    private Long port ;

    public ServiceResponse(String serviceName, String methodName, Long port) {
        this.serviceName = serviceName;
        this.methodName = methodName;
        this.port = port;
    }

    public ServiceResponse() {
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getMethodName() {
        return methodName;
    }

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }

    public Long getPort() {
        return port;
    }

    public void setPort(Long port) {
        this.port = port;
    }
}
