package com.duoc.radar.oportunidades.controller;

import com.duoc.radar.oportunidades.dto.AsignacionRequest;
import com.duoc.radar.oportunidades.dto.EstadoRequest;
import com.duoc.radar.oportunidades.model.Oportunidad;
import com.duoc.radar.oportunidades.service.OportunidadService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/oportunidades")
public class OportunidadController {

    private final OportunidadService service;

    public OportunidadController(OportunidadService service) {
        this.service = service;
    }

    // GET /api/oportunidades                 -> todas (supervisor)
    // GET /api/oportunidades?ejecutivoId=2   -> solo las de un ejecutivo
    @GetMapping
    public List<Oportunidad> listar(@RequestParam(required = false) Integer ejecutivoId) {
        return service.listar(ejecutivoId);
    }

    @GetMapping("/{id}")
    public Oportunidad obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Oportunidad crear(@Valid @RequestBody Oportunidad oportunidad) {
        return service.crear(oportunidad);
    }

    @PutMapping("/{id}")
    public Oportunidad actualizar(@PathVariable Integer id, @Valid @RequestBody Oportunidad datos) {
        return service.actualizar(id, datos);
    }

    // PATCH /api/oportunidades/5/estado   {"estado":"EN_GESTION"}
    @PatchMapping("/{id}/estado")
    public Oportunidad cambiarEstado(@PathVariable Integer id, @Valid @RequestBody EstadoRequest request) {
        return service.cambiarEstado(id, request.estado());
    }

    // PATCH /api/oportunidades/5/ejecutivo   {"ejecutivoId":2}
    @PatchMapping("/{id}/ejecutivo")
    public Oportunidad reasignar(@PathVariable Integer id, @Valid @RequestBody AsignacionRequest request) {
        return service.reasignar(id, request.ejecutivoId());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
