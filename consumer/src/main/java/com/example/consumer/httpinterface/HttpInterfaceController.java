package com.example.consumer.httpinterface;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/httpInterface-webClient")
@RequiredArgsConstructor
public class HttpInterfaceController {

private final ProviderHttpInterface webClientHttpInterface;

    @GetMapping("/instance")
    public String getInstance() {
        return webClientHttpInterface.getInstanceInfo();
    }
}


