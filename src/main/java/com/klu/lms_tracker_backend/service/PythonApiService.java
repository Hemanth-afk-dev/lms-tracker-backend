package com.klu.lms_tracker_backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PythonApiService {

    public String fetchAssignments() {
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(
            "http://127.0.0.1:8000/assignments",
            String.class
        );
    }
}