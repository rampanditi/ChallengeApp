package com.embarkx.ChallengeApp.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Ram {

    @GetMapping("/display")
    public String Display() {
        return "Hello, World!";
    }
    @GetMapping("/hi")
    public String hi() {
        return "Hello, World!";
    }
}
