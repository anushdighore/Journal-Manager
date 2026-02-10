package io.dighore.Journal.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelperController {
    @GetMapping("/health")
    public String greet(){
        return "Health Check OK";
    }
}
