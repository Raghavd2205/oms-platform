package com.oms.auth_service.auth.controller;

import com.oms.auth_service.auth.dto.RegisterRequest;
import com.oms.auth_service.auth.dto.RegisterResponse;
import com.oms.auth_service.auth.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> registerUser(@RequestBody RegisterRequest request){
        return ResponseEntity.ok(this.authService.registerUser(request));
    }
}
