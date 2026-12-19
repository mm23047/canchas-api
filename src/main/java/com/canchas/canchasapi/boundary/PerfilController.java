package com.canchas.canchasapi.boundary;

import com.canchas.canchasapi.control.UsuarioPrincipalDAO;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PerfilController {

    public record Perfil(Long id, String usuario, String nombre) {}

    @GetMapping("/api/admin/yo")
    public Perfil yo(@AuthenticationPrincipal UsuarioPrincipalDAO u) {
        return new Perfil(u.getId(), u.getUsername(), u.getNombre());
    }
}