package com.oms.auth_service.auth.controller;

import com.oms.auth_service.auth.dto.LoginRequest;
import com.oms.auth_service.auth.dto.LoginResponse;
import com.oms.auth_service.auth.dto.RegisterRequest;
import com.oms.auth_service.auth.dto.RegisterResponse;
import com.oms.auth_service.auth.service.AuthService;
import com.oms.auth_service.common.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/register")
    public ApiResponse<ResponseEntity<RegisterResponse>> registerUser(@RequestBody RegisterRequest request){
        return ApiResponse.created("User Registered Successfully !!",ResponseEntity.ok(this.authService.registerUser(request)));
    }
    @PostMapping("/login")
    public ApiResponse<ResponseEntity<LoginResponse>> loginUser(@RequestBody LoginRequest request){
        return ApiResponse.success("Logged In",ResponseEntity.ok(this.authService.loginUser(request)));
    }
}
