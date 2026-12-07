package com.duoc.radar.usuarios.service;

import com.duoc.radar.usuarios.dto.ActualizarPerfilRequest;
import com.duoc.radar.usuarios.model.Usuario;
import com.duoc.radar.usuarios.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario obtenerPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
    }

    public Usuario actualizarPerfil(Long id, ActualizarPerfilRequest request) {
        Usuario usuario = obtenerPorId(id);

        usuarioRepository.findByCorreo(request.getCorreo().trim()).ifPresent(existente -> {
            if (!existente.getId().equals(id)) {
                throw new IllegalArgumentException("El correo ya está en uso por otro usuario");
            }
        });

        usuario.setNombre(request.getNombre().trim());
        usuario.setCorreo(request.getCorreo().trim());

        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            if (request.getPassword().length() < 4) {
                throw new IllegalArgumentException("La contraseña debe tener al menos 4 caracteres");
            }
            usuario.setPassword(request.getPassword());
        }

        return usuarioRepository.save(usuario);
    }
    public List<Usuario> listarEjecutivos() {
        return usuarioRepository.findByRol("EJECUTIVO");
    }
}