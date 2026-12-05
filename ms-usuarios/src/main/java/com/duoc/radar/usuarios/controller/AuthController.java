package com.duoc.radar.usuarios.controller;

import com.duoc.radar.usuarios.dto.LoginRequest;
import com.duoc.radar.usuarios.model.Usuario;
import com.duoc.radar.usuarios.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public Usuario login(@Valid @RequestBody LoginRequest request) {
        return service.login(request.correo(), request.password());
    }
}
