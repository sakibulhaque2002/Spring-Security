package com.example.securitydemo.controller;

import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api")
public class ApiController {

    @GetMapping("/profile")
    public ResponseEntity<String> profile(Principal p) {
        return ResponseEntity.ok(
                "Profile accessed by: " + (p == null ? "anonymous" : p.getName())
        );
    }

    @GetMapping("/orders")
    public ResponseEntity<String> orders(Principal p) {
        return ResponseEntity.ok(
                "Orders accessed by: " + (p == null ? "anonymous" : p.getName())
        );
    }

    @GetMapping("/reports")
    public ResponseEntity<String> reports(Principal p) {
        return ResponseEntity.ok(
                "Reports accessed by: " + (p == null ? "anonymous" : p.getName())
        );
    }

    @GetMapping("/admin")
    public ResponseEntity<String> admin(Principal p) {
        return ResponseEntity.ok(
                "Admin accessed by: " + (p == null ? "anonymous" : p.getName())
        );
    }

    @GetMapping("/public")
    public String publicEndpoint() {
        return "No authentication required.";
    }

    @GetMapping("/auth")
    public String authCheck(Principal p) {
        return "Authenticated as: " + p.getName();
    }
}
