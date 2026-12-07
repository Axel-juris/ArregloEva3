package com.duoc.radar.usuarios.service;

import com.duoc.radar.usuarios.dto.LoginRequest;
import com.duoc.radar.usuarios.dto.RecuperarPasswordRequest;
import com.duoc.radar.usuarios.dto.RegistroRequest;
import com.duoc.radar.usuarios.model.Usuario;
import com.duoc.radar.usuarios.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;

    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByCorreo(request.getCorreo())
                .orElseThrow(() -> new IllegalArgumentException("Credenciales incorrectas"));

        if (!usuario.getPassword().equals(request.getPassword())) {
            throw new IllegalArgumentException("Credenciales incorrectas");
        }
        return usuario;
    }

    public Usuario registrar(RegistroRequest request) {
        if (usuarioRepository.findByCorreo(request.getCorreo()).isPresent()) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }

        String rolFinal = (request.getRol() == null || request.getRol().isBlank())
                ? "EJECUTIVO"
                : request.getRol().trim().toUpperCase();

        Usuario nuevo = new Usuario(
                request.getNombre().trim(),
                request.getCorreo().trim(),
                request.getPassword(),
                rolFinal
        );
        return usuarioRepository.save(nuevo);
    }

    public void recuperarPassword(RecuperarPasswordRequest request) {
        Usuario usuario = usuarioRepository.findByCorreo(request.getCorreo().trim())
                .orElseThrow(() -> new IllegalArgumentException("No existe una cuenta con ese correo"));

        usuario.setPassword(request.getNuevaPassword());
        usuarioRepository.save(usuario);
    }
}