package com.example.simpleapiwithenvironmentprofiles.services;

import lombok.Data;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;

import java.util.Map;
import java.util.HashMap;

@Data
@Component
public class WelcomeService {

    @Value("${app.message}")
    private String welcomeMessage;

    @Value("${app.api.url}")
    private String url;

    public Map<String, String> getEnvironmentProfileValues() {
        Map<String, String> environmentProfileValues = new HashMap<>();

        environmentProfileValues.put("message", welcomeMessage);
        environmentProfileValues.put("apiUrl", url);

        return environmentProfileValues;
    }

}
