package com.duoc.radar.usuarios.config;

import com.duoc.radar.usuarios.model.Usuario;
import com.duoc.radar.usuarios.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatosIniciales {

    @Bean
    CommandLineRunner initUsuarios(UsuarioRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Usuario("Carlos Supervisor", "supervisor@radar.cl", "1234", "SUPERVISOR"));
                repo.save(new Usuario("Ana Ejecutiva", "ejecutivo@radar.cl", "1234", "EJECUTIVO"));
                repo.save(new Usuario("Admin Sistema", "admin@radar.cl", "1234", "ADMINISTRADOR"));
                repo.save(new Usuario("Luis Auditor", "auditor@radar.cl", "1234", "AUDITOR"));
            }
        };
    }
}