package com.example.app;

import jakarta.validation.constraints.Size;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** An example of an API endpoint: replace it with your own. */
@RestController
public class HelloController {

    public record Greeting(String message) {
    }

    @GetMapping("/hello")
    public Greeting hello(@RequestParam(required = false) @Size(min = 1, max = 50) String name) {
        return new Greeting("Hello, " + (name == null ? "World" : name) + "!");
    }
}
