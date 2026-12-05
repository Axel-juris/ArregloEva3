package com.duoc.radar.oportunidades.controller;

import com.duoc.radar.oportunidades.model.Organizacion;
import com.duoc.radar.oportunidades.service.OrganizacionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organizaciones")
public class OrganizacionController {

    private final OrganizacionService service;

    public OrganizacionController(OrganizacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Organizacion> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Organizacion obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Organizacion crear(@Valid @RequestBody Organizacion organizacion) {
        return service.crear(organizacion);
    }

    @PutMapping("/{id}")
    public Organizacion actualizar(@PathVariable Integer id, @Valid @RequestBody Organizacion datos) {
        return service.actualizar(id, datos);
    }

    // Borrado en cascada: seguimientos -> oportunidades -> contactos -> organización
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
