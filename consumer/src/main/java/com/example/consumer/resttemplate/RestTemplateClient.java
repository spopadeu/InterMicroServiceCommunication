package com.example.consumer.resttemplate;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@RequiredArgsConstructor
@Service
public class RestTemplateClient {


    private static final String PROVIDER_URL = "http://localhost:8088/api";

    private final RestTemplate restTemplate;


    public String getInstanceInfo() {
        return restTemplate.getForObject(PROVIDER_URL + "/provider-info", String.class);
    }

}
