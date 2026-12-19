package com.canchas.canchasapi.control;

import com.canchas.canchasapi.entity.Usuario;
import com.canchas.canchasapi.entity.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminInicialDAO implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(AdminInicialDAO.class);

    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;
    private final String nombre;
    private final String usuario;
    private final String password;

    public AdminInicialDAO(UsuarioRepository repo, PasswordEncoder encoder,
                        @Value("${app.admin.nombre}") String nombre,
                        @Value("${app.admin.usuario}") String usuario,
                        @Value("${app.admin.password}") String password) {
        this.repo = repo;
        this.encoder = encoder;
        this.nombre = nombre;
        this.usuario = usuario;
        this.password = password;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (repo.count() > 0) {
            return;
        }
        if (password == null || password.isBlank()) {
            log.warn("No hay usuarios y app.admin.password está vacío: no se creó el usuario inicial.");
            return;
        }
        Usuario u = new Usuario();
        u.setNombre(nombre);
        u.setUsuario(usuario.trim().toLowerCase());
        u.setPasswordHash(encoder.encode(password));
        repo.save(u);
        log.info("Usuario inicial '{}' creado.", u.getUsuario());
    }
}