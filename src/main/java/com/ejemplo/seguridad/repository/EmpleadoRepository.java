package com.ejemplo.seguridad.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ejemplo.seguridad.model.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
}
