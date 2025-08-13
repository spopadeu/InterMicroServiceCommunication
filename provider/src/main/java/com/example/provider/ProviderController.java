package com.example.provider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ProviderController {

    @Value("${server.port}")
    private String port;

    private final String instanceId =  UUID.randomUUID().toString();

    @GetMapping(path = "/provider-info")
    public String getProviderInfo() {
        return "Get Info Request received on Port " + port + "on Instance: " + instanceId;
    }
}
