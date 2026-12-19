package com.canchas.canchasapi.control;

import com.canchas.canchasapi.entity.Usuario;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class UsuarioPrincipalDAO implements UserDetails {

    private final Long id;
    private final String usuario;
    private final String nombre;
    private final String passwordHash;
    private final boolean activo;

    public UsuarioPrincipalDAO(Usuario u) {
        this.id = u.getId();
        this.usuario = u.getUsuario();
        this.nombre = u.getNombre();
        this.passwordHash = u.getPasswordHash();
        this.activo = u.isActivo();
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_PERSONAL"));
    }

    @Override public String getPassword() { return passwordHash; }
    @Override public String getUsername() { return usuario; }
    @Override public boolean isEnabled() { return activo; }
}