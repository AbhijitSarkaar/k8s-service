package com.service.k8s_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class APIController {
    @GetMapping("/api")
    public ResponseEntity<String> getResponse() {
        return new ResponseEntity<>(
                "api response",
                HttpStatus.OK
        );
    }
}
