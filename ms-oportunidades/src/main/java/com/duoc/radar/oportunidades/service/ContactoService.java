package com.duoc.radar.oportunidades.service;

import com.duoc.radar.oportunidades.model.Contacto;
import com.duoc.radar.oportunidades.model.Oportunidad;
import com.duoc.radar.oportunidades.repository.ContactoRepository;
import com.duoc.radar.oportunidades.repository.OportunidadRepository;
import com.duoc.radar.oportunidades.repository.OrganizacionRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ContactoService {

    private final ContactoRepository repo;
    private final OrganizacionRepository organizacionRepo;
    private final OportunidadRepository oportunidadRepo;

    public ContactoService(ContactoRepository repo,
                           OrganizacionRepository organizacionRepo,
                           OportunidadRepository oportunidadRepo) {
        this.repo = repo;
        this.organizacionRepo = organizacionRepo;
        this.oportunidadRepo = oportunidadRepo;
    }

    // organizacionId null -> todos; con valor -> los de esa organización
    public List<Contacto> listar(Integer organizacionId) {
        return organizacionId == null ? repo.findAll() : repo.findByOrganizacionId(organizacionId);
    }

    public Contacto obtener(Integer id) {
        return repo.findById(id).orElseThrow(() -> noEncontrado(id));
    }

    public Contacto crear(Contacto contacto) {
        verificarOrganizacion(contacto.getOrganizacionId());
        contacto.setId(null);
        return repo.save(contacto);
    }

    public Contacto actualizar(Integer id, Contacto datos) {
        Contacto existente = repo.findById(id).orElseThrow(() -> noEncontrado(id));
        verificarOrganizacion(datos.getOrganizacionId());
        BeanUtils.copyProperties(datos, existente, "id");
        return repo.save(existente);
    }

    // Al borrar un contacto, sus oportunidades quedan sin contacto (no se borran)
    @Transactional
    public void eliminar(Integer id) {
        if (!repo.existsById(id)) {
            throw noEncontrado(id);
        }
        List<Oportunidad> relacionadas = oportunidadRepo.findByContactoId(id);
        relacionadas.forEach(o -> o.setContactoId(null));
        oportunidadRepo.saveAll(relacionadas);
        repo.deleteById(id);
    }

    private void verificarOrganizacion(Integer organizacionId) {
        if (!organizacionRepo.existsById(organizacionId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La organización " + organizacionId + " no existe");
        }
    }

    private ResponseStatusException noEncontrado(Integer id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Contacto " + id + " no encontrado");
    }
}
