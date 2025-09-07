package org.mhd.apigateway;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class FallbackController {

    @RequestMapping("/fallback/greet")
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public Map<String,Object> greetingFallback() {
        return Map.of(
                "message", "سرویس سلام در دسترس نیست. لطفاً بعداً امتحان کنید.",
                "status", "FALLBACK"
        );
    }
}
