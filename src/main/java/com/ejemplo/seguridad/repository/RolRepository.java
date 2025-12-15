package com.ejemplo.seguridad.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ejemplo.seguridad.model.Rol;

public interface RolRepository extends JpaRepository<Rol, Long> {
}
