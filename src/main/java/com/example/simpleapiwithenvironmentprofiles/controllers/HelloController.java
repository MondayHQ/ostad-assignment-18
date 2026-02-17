package com.example.simpleapiwithenvironmentprofiles.controllers;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

// Local Imports
import com.example.simpleapiwithenvironmentprofiles.services.WelcomeService;


@RestController
@RequestMapping(path = "/api/status")
public class HelloController {

    private final WelcomeService welcomeService;

    public HelloController(WelcomeService welcomeService) {
        this.welcomeService = welcomeService;
    }

    @GetMapping
    public Map<String, String> hello() {
        return welcomeService.getEnvironmentProfileValues();
    }

}
