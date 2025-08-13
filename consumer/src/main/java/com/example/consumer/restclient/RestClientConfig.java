package com.example.consumer.restclient;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    @LoadBalanced
    public RestClient.Builder loadbalancedRestClientBuilder() {
        return RestClient.builder();
    }

    @Bean
    @LoadBalanced
    public RestClient restClient(RestClient.Builder builder) {
        //String providerUrl = "http://localhost:8088/api";
        String providerUrl = "http://provider/api";
        return builder.baseUrl(providerUrl).build();
    }
}
