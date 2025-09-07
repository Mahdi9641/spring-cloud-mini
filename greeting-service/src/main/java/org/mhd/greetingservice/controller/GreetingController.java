package org.mhd.greetingservice.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/greet")
public class GreetingController {

    @GetMapping
    public Map<String, Object> hello() {
        return Map.of(
                "message", "سلام از Greeting Service 👋",
                "time", OffsetDateTime.now().toString()
        );
    }

    @GetMapping("/{name}")
    public Map<String, Object> helloName(@PathVariable("name") String name) {
        return Map.of(
                "message", "سلام " + name + "!",
                "time", OffsetDateTime.now().toString()
        );
    }
}

