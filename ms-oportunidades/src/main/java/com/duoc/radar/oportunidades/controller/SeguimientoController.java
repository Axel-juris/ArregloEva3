package com.duoc.radar.oportunidades.controller;

import com.duoc.radar.oportunidades.model.Seguimiento;
import com.duoc.radar.oportunidades.service.SeguimientoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seguimientos")
public class SeguimientoController {

    private final SeguimientoService service;

    public SeguimientoController(SeguimientoService service) {
        this.service = service;
    }

    // GET /api/seguimientos                    -> todos
    // GET /api/seguimientos?oportunidadId=5    -> historial de una oportunidad (el más reciente primero)
    @GetMapping
    public List<Seguimiento> listar(@RequestParam(required = false) Integer oportunidadId) {
        return service.listar(oportunidadId);
    }

    @GetMapping("/{id}")
    public Seguimiento obtener(@PathVariable Integer id) {
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Seguimiento crear(@Valid @RequestBody Seguimiento seguimiento) {
        return service.crear(seguimiento);
    }

    @PutMapping("/{id}")
    public Seguimiento actualizar(@PathVariable Integer id, @Valid @RequestBody Seguimiento datos) {
        return service.actualizar(id, datos);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
