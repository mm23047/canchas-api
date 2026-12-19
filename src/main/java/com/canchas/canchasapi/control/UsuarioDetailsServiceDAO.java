package com.canchas.canchasapi.control;

import com.canchas.canchasapi.entity.UsuarioRepository;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UsuarioDetailsServiceDAO implements UserDetailsService {

    private final UsuarioRepository repo;

    public UsuarioDetailsServiceDAO(UsuarioRepository repo) {
        this.repo = repo;
    }

    @Override
    public UsuarioPrincipalDAO loadUserByUsername(String usuario) throws UsernameNotFoundException {
        return repo.findByUsuario(usuario.trim().toLowerCase())
                .map(UsuarioPrincipalDAO::new)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
    }
}