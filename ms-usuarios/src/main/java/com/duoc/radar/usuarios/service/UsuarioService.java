package com.duoc.radar.usuarios.service;

import com.duoc.radar.usuarios.model.Usuario;
import com.duoc.radar.usuarios.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository repo) {
        this.repo = repo;
    }

    public List<Usuario> listar() {
        return repo.findAll();
    }

    public List<Usuario> ejecutivos() {
        return repo.findByRol("EJECUTIVO");
    }

    public Usuario obtener(Integer id) {
        return repo.findById(id).orElseThrow(() -> noEncontrado(id));
    }

    public Usuario crear(Usuario usuario) {
        if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La clave es obligatoria");
        }
        usuario.setId(null); // el id lo genera la base de datos
        return repo.save(usuario);
    }

    public Usuario actualizar(Integer id, Usuario datos) {
        Usuario existente = repo.findById(id).orElseThrow(() -> noEncontrado(id));
        existente.setNombre(datos.getNombre());
        existente.setCorreo(datos.getCorreo());
        existente.setRol(datos.getRol());
        // Si no se envía clave, se conserva la actual
        if (datos.getPassword() != null && !datos.getPassword().isBlank()) {
            existente.setPassword(datos.getPassword());
        }
        return repo.save(existente);
    }

    public void eliminar(Integer id) {
        if (!repo.existsById(id)) {
            throw noEncontrado(id);
        }
        repo.deleteById(id);
    }

    private ResponseStatusException noEncontrado(Integer id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario " + id + " no encontrado");
    }
}
