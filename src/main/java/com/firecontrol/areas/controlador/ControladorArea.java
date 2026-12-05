package com.firecontrol.areas.controlador;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.firecontrol.areas.entidad.Area;
import com.firecontrol.areas.servicio.ServicioArea;

import java.util.List;
@RestController
@RequestMapping("/api/v1/areas")
public class ControladorArea {
 private final ServicioArea servicio;
 public ControladorArea(ServicioArea servicio) { this.servicio = servicio; }
 @GetMapping public List<Area> listar() { return servicio.listar(); }
 @GetMapping("/{id}") public Area obtener(@PathVariable("id") Long id) { return servicio.obtener(id); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Area crear(@Valid @RequestBody Area entidad) { entidad.setId(null); return servicio.guardar(entidad); }
 @PutMapping("/{id}") public Area actualizar(@PathVariable("id") Long id, @Valid @RequestBody Area entidad) { servicio.obtener(id); entidad.setId(id); return servicio.guardar(entidad); }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable("id") Long id) { servicio.eliminar(id); }
}
