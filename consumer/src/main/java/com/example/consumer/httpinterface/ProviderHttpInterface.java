package com.example.consumer.httpinterface;

import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

public interface ProviderHttpInterface {

    @HttpExchange(method = "GET",url = "/provider-info")
    String getInstanceInfo();
}
