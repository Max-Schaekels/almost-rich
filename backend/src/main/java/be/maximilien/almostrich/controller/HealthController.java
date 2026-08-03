package be.maximilien.almostrich.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.Map;

@RestController
@RequestMapping("/api/health")
@SecurityRequirement(name = "bearerAuth")
public class HealthController {

    @GetMapping
    public Map<String, String> getHealth() {
        return Map.of(
                "status", "UP",
                "application", "AlmostRich"
        );
    }
}