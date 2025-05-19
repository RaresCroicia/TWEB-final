package com.mobylab.springbackend.controller;

import com.mobylab.springbackend.dto.auth.LoginDto;
import com.mobylab.springbackend.dto.auth.RegisterDto;
import com.mobylab.springbackend.dto.auth.LoginResponseDto;
import com.mobylab.springbackend.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
@Tag(name = "Authentication", description = "Authentication management APIs")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Operation(
        summary = "Register a new user",
        description = "Register a new user with the provided details"
    )
    @ApiResponse(
        responseCode = "200",
        description = "User registered successfully"
    )
    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterDto registerDto) {
        authService.register(registerDto);
        return ResponseEntity.ok("User registered successfully");
    }

    @Operation(
        summary = "Login user",
        description = "Login with email and password to get JWT token"
    )
    @ApiResponse(
        responseCode = "200",
        description = "Login successful, returns JWT token"
    )
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginDto loginDto) {
        LoginResponseDto response = authService.login(loginDto);
        return ResponseEntity.ok(response);
    }
}
