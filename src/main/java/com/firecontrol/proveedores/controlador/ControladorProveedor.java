package com.firecontrol.proveedores.controlador;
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

import com.firecontrol.proveedores.entidad.Proveedor;
import com.firecontrol.proveedores.servicio.ServicioProveedor;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1/proveedores")
public class ControladorProveedor {
 private final ServicioProveedor servicio;
 public ControladorProveedor(ServicioProveedor servicio) { this.servicio = servicio; }
 @GetMapping public List<Proveedor> listar() { return servicio.listar(); }
 @GetMapping("/{id}") public Proveedor obtener(@PathVariable("id") Long id) { return servicio.obtener(id); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Proveedor crear(@Valid @RequestBody Proveedor entidad) { entidad.setId(null); return servicio.guardar(entidad); }
 @PutMapping("/{id}") public Proveedor actualizar(@PathVariable("id") Long id, @Valid @RequestBody Proveedor entidad) { servicio.obtener(id); entidad.setId(id); return servicio.guardar(entidad); }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable("id") Long id) { servicio.eliminar(id); }
}
