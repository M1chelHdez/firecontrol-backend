package com.firecontrol.detallesmantenimiento.controlador;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.firecontrol.detallesmantenimiento.entidad.DetalleMantenimiento;
import com.firecontrol.detallesmantenimiento.servicio.ServicioDetalleMantenimiento;

import java.util.List;
@RestController
@RequestMapping("/api/v1/detalles-mantenimiento")
public class ControladorDetalleMantenimiento {
 private final ServicioDetalleMantenimiento servicio;
 public ControladorDetalleMantenimiento(ServicioDetalleMantenimiento servicio) { this.servicio = servicio; }
 @GetMapping public List<DetalleMantenimiento> listar() { return servicio.listar(); }
 @GetMapping("/{id}") public DetalleMantenimiento obtener(@PathVariable("id") Long id) { return servicio.obtener(id); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public DetalleMantenimiento crear(@Valid @RequestBody DetalleMantenimiento entidad) { entidad.setId(null); return servicio.guardar(entidad); }
 @PutMapping("/{id}") public DetalleMantenimiento actualizar(@PathVariable("id") Long id, @Valid @RequestBody DetalleMantenimiento entidad) { servicio.obtener(id); entidad.setId(id); return servicio.guardar(entidad); }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable("id") Long id) { servicio.eliminar(id); }
}
