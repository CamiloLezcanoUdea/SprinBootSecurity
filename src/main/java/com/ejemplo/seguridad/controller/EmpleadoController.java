package com.ejemplo.seguridad.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import com.ejemplo.seguridad.repository.EmpleadoRepository;
import com.ejemplo.seguridad.model.Empleado;

@RestController
@RequestMapping("/empleados")
public class EmpleadoController {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @GetMapping
    public List<Empleado> listar() {
        return empleadoRepository.findAll();
    }

    @PostMapping
    public Empleado guardar(@RequestBody Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    @PutMapping("/{id}")
    public Empleado editar(@PathVariable Long id, @RequestBody Empleado empleado) {
        Empleado e = empleadoRepository.findById(id).orElseThrow();
        e.setNombre(empleado.getNombre());
        e.setCargo(empleado.getCargo());
        e.setSalario(empleado.getSalario());
        return empleadoRepository.save(e);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        empleadoRepository.deleteById(id);
    }
}
