package com.example.consumer.restclient;


import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class ProviderRestClient {

    private final RestClient restClient;

    @LoadBalanced
    public String getProviderInfo(){
        return restClient
                .get()
                .uri("/provider-info")
                .retrieve()
                .body(String.class);
    }

}
