package com.av.libraryManagement.controllers;

import com.av.libraryManagement.DTOs.LoginRequestDTO;
import com.av.libraryManagement.DTOs.LoginResponseDTO;
import com.av.libraryManagement.DTOs.RegisterRequestDTO;
import com.av.libraryManagement.entities.User;
import com.av.libraryManagement.services.AuthenticationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@PreAuthorize("hasRole('ADMIN')")
public class AuthController {
    private AuthenticationService authenticationService;

    @PostMapping("/register-user")
    public ResponseEntity<User> registerNormalUser(@RequestBody RegisterRequestDTO register) {
        return ResponseEntity.ok((authenticationService.saveNormalUser(register)));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO) {
        return ResponseEntity.ok(authenticationService.login(loginRequestDTO));
    }
}
