package com.duoc.radar.oportunidades.service;

import com.duoc.radar.oportunidades.model.Seguimiento;
import com.duoc.radar.oportunidades.repository.OportunidadRepository;
import com.duoc.radar.oportunidades.repository.SeguimientoRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SeguimientoService {

    private final SeguimientoRepository repo;
    private final OportunidadRepository oportunidadRepo;

    public SeguimientoService(SeguimientoRepository repo, OportunidadRepository oportunidadRepo) {
        this.repo = repo;
        this.oportunidadRepo = oportunidadRepo;
    }

    // oportunidadId null -> todos; con valor -> historial de esa oportunidad (el más reciente primero)
    public List<Seguimiento> listar(Integer oportunidadId) {
        return oportunidadId == null ? repo.findAll() : repo.findByOportunidadIdOrderByIdDesc(oportunidadId);
    }

    public Seguimiento obtener(Integer id) {
        return repo.findById(id).orElseThrow(() -> noEncontrado(id));
    }

    public Seguimiento crear(Seguimiento seguimiento) {
        verificarOportunidad(seguimiento.getOportunidadId());
        seguimiento.setId(null);
        return repo.save(seguimiento);
    }

    public Seguimiento actualizar(Integer id, Seguimiento datos) {
        Seguimiento existente = repo.findById(id).orElseThrow(() -> noEncontrado(id));
        verificarOportunidad(datos.getOportunidadId());
        BeanUtils.copyProperties(datos, existente, "id");
        return repo.save(existente);
    }

    public void eliminar(Integer id) {
        if (!repo.existsById(id)) {
            throw noEncontrado(id);
        }
        repo.deleteById(id);
    }

    private void verificarOportunidad(Integer oportunidadId) {
        if (!oportunidadRepo.existsById(oportunidadId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La oportunidad " + oportunidadId + " no existe");
        }
    }

    private ResponseStatusException noEncontrado(Integer id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Seguimiento " + id + " no encontrado");
    }
}
