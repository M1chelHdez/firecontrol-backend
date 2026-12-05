package com.firecontrol.mantenimientos.controlador;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.firecontrol.mantenimientos.entidad.Mantenimiento;
import com.firecontrol.mantenimientos.servicio.ServicioMantenimiento;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1/mantenimientos")
public class ControladorMantenimiento {
 private final ServicioMantenimiento servicio;
 public ControladorMantenimiento(ServicioMantenimiento servicio) { this.servicio = servicio; }
 @GetMapping public List<Mantenimiento> listar() { return servicio.listar(); }
 @GetMapping("/{id}") public Mantenimiento obtener(@PathVariable("id") Long id) { return servicio.obtener(id); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Mantenimiento crear(@Valid @RequestBody Mantenimiento entidad) { entidad.setId(null); return servicio.guardar(entidad); }
 @PutMapping("/{id}") public Mantenimiento actualizar(@PathVariable("id") Long id, @Valid @RequestBody Mantenimiento entidad) { servicio.obtener(id); entidad.setId(id); return servicio.guardar(entidad); }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable("id") Long id) { servicio.eliminar(id); }
}
