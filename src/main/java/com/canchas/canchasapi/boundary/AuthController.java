package com.canchas.canchasapi.boundary;

import com.canchas.canchasapi.control.JwtServiceDAO;
import com.canchas.canchasapi.control.UsuarioDetailsServiceDAO;
import com.canchas.canchasapi.control.UsuarioPrincipalDAO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    public record SolicitudLogin(@NotBlank String usuario, @NotBlank String password) {}

    public record RespuestaLogin(String token, String nombre) {}

    private final UsuarioDetailsServiceDAO usuarios;
    private final PasswordEncoder encoder;
    private final JwtServiceDAO jwt;

    public AuthController(UsuarioDetailsServiceDAO usuarios, PasswordEncoder encoder, JwtServiceDAO jwt) {
        this.usuarios = usuarios;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    @PostMapping("/login")
    public RespuestaLogin login(@Valid @RequestBody SolicitudLogin s) {
        UsuarioPrincipalDAO u;
        try {
            u = usuarios.loadUserByUsername(s.usuario());
        } catch (UsernameNotFoundException e) {
            throw new BadCredentialsException("Credenciales inválidas");
        }
        if (!u.isEnabled() || !encoder.matches(s.password(), u.getPassword())) {
            throw new BadCredentialsException("Credenciales inválidas");
        }
        return new RespuestaLogin(jwt.generar(u.getUsername()), u.getNombre());
    }
}