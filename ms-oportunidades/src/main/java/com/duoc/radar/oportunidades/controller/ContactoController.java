package com.duoc.radar.oportunidades.controller;

import com.duoc.radar.oportunidades.model.Contacto;
import com.duoc.radar.oportunidades.service.ContactoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contactos")
public class ContactoController {

    private final ContactoService service;

    public ContactoController(ContactoService service) {
        this.service = service;
    }

    // GET /api/contactos                      -> todos
    // GET /api/contactos?organizacionId=3     -> los de una organización
    @GetMapping
    public List<Contacto> listar(@RequestParam(required = false) Integer organizacionId) {
        return service.listar(organizacionId);
    }

    @GetMapping("/{id}")
    public Contacto obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Contacto crear(@Valid @RequestBody Contacto contacto) {
        return service.crear(contacto);
    }

    @PutMapping("/{id}")
    public Contacto actualizar(@PathVariable Integer id, @Valid @RequestBody Contacto datos) {
        return service.actualizar(id, datos);
    }

    // Al borrar un contacto, sus oportunidades quedan sin contacto (no se borran)
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
