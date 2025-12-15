package com.ejemplo.seguridad.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ejemplo.seguridad.model.Usuario;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);
}
