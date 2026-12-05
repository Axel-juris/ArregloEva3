package com.duoc.radar.oportunidades.service;

import com.duoc.radar.oportunidades.model.Oportunidad;
import com.duoc.radar.oportunidades.repository.ContactoRepository;
import com.duoc.radar.oportunidades.repository.OportunidadRepository;
import com.duoc.radar.oportunidades.repository.OrganizacionRepository;
import com.duoc.radar.oportunidades.repository.SeguimientoRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class OportunidadService {

    private final OportunidadRepository repo;
    private final OrganizacionRepository organizacionRepo;
    private final ContactoRepository contactoRepo;
    private final SeguimientoRepository seguimientoRepo;

    public OportunidadService(OportunidadRepository repo,
                              OrganizacionRepository organizacionRepo,
                              ContactoRepository contactoRepo,
                              SeguimientoRepository seguimientoRepo) {
        this.repo = repo;
        this.organizacionRepo = organizacionRepo;
        this.contactoRepo = contactoRepo;
        this.seguimientoRepo = seguimientoRepo;
    }

    // ejecutivoId null -> todas (supervisor); con valor -> solo las de ese ejecutivo
    public List<Oportunidad> listar(Integer ejecutivoId) {
        return ejecutivoId == null ? repo.findAll() : repo.findByEjecutivoId(ejecutivoId);
    }

    public Oportunidad obtener(Integer id) {
        return repo.findById(id).orElseThrow(() -> noEncontrada(id));
    }

    public Oportunidad crear(Oportunidad oportunidad) {
        verificarReferencias(oportunidad);
        oportunidad.setId(null);
        return repo.save(oportunidad);
    }

    public Oportunidad actualizar(Integer id, Oportunidad datos) {
        Oportunidad existente = repo.findById(id).orElseThrow(() -> noEncontrada(id));
        verificarReferencias(datos);
        BeanUtils.copyProperties(datos, existente, "id");
        return repo.save(existente);
    }

    public Oportunidad cambiarEstado(Integer id, String estado) {
        Oportunidad existente = repo.findById(id).orElseThrow(() -> noEncontrada(id));
        existente.setEstado(estado);
        return repo.save(existente);
    }

    public Oportunidad reasignar(Integer id, Integer ejecutivoId) {
        Oportunidad existente = repo.findById(id).orElseThrow(() -> noEncontrada(id));
        existente.setEjecutivoId(ejecutivoId);
        return repo.save(existente);
    }

    @Transactional
    public void eliminar(Integer id) {
        if (!repo.existsById(id)) {
            throw noEncontrada(id);
        }
        seguimientoRepo.deleteByOportunidadId(id);
        repo.deleteById(id);
    }

    private void verificarReferencias(Oportunidad o) {
        if (!organizacionRepo.existsById(o.getOrganizacionId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La organización " + o.getOrganizacionId() + " no existe");
        }
        if (o.getContactoId() != null && !contactoRepo.existsById(o.getContactoId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El contacto " + o.getContactoId() + " no existe");
        }
    }

    private ResponseStatusException noEncontrada(Integer id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Oportunidad " + id + " no encontrada");
    }
}
