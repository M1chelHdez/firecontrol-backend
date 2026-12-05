package com.firecontrol.inspecciones.controlador;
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

import com.firecontrol.inspecciones.entidad.Inspeccion;
import com.firecontrol.inspecciones.servicio.ServicioInspeccion;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1/inspecciones")
public class ControladorInspeccion {
 private final ServicioInspeccion servicio;
 public ControladorInspeccion(ServicioInspeccion servicio) { this.servicio = servicio; }
 @GetMapping public List<Inspeccion> listar() { return servicio.listar(); }
 @GetMapping("/{id}") public Inspeccion obtener(@PathVariable("id") Long id) { return servicio.obtener(id); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Inspeccion crear(@Valid @RequestBody Inspeccion entidad) { entidad.setId(null); return servicio.guardar(entidad); }
 @PutMapping("/{id}") public Inspeccion actualizar(@PathVariable("id") Long id, @Valid @RequestBody Inspeccion entidad) { servicio.obtener(id); entidad.setId(id); return servicio.guardar(entidad); }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable("id") Long id) { servicio.eliminar(id); }
}
