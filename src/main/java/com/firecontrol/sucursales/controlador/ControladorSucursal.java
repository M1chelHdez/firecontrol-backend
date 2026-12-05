package com.firecontrol.sucursales.controlador;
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

import com.firecontrol.sucursales.entidad.Sucursal;
import com.firecontrol.sucursales.servicio.ServicioSucursal;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1/sucursales")
public class ControladorSucursal {
 private final ServicioSucursal servicio;
 public ControladorSucursal(ServicioSucursal servicio) { this.servicio = servicio; }
 @GetMapping public List<Sucursal> listar() { return servicio.listar(); }
 @GetMapping("/{id}") public Sucursal obtener(@PathVariable("id") Long id) { return servicio.obtener(id); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Sucursal crear(@Valid @RequestBody Sucursal entidad) { entidad.setId(null); return servicio.guardar(entidad); }
 @PutMapping("/{id}") public Sucursal actualizar(@PathVariable("id") Long id, @Valid @RequestBody Sucursal entidad) { servicio.obtener(id); entidad.setId(id); return servicio.guardar(entidad); }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable("id") Long id) { servicio.eliminar(id); }
}
