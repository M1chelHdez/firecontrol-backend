package com.firecontrol.productos.controlador;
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

import com.firecontrol.productos.entidad.Producto;
import com.firecontrol.productos.servicio.ServicioProducto;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1/productos")
public class ControladorProducto {
 private final ServicioProducto servicio;
 public ControladorProducto(ServicioProducto servicio) { this.servicio = servicio; }
 @GetMapping public List<Producto> listar() { return servicio.listar(); }
 @GetMapping("/{id}") public Producto obtener(@PathVariable("id") Long id) { return servicio.obtener(id); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Producto crear(@Valid @RequestBody Producto entidad) { entidad.setId(null); return servicio.guardar(entidad); }
 @PutMapping("/{id}") public Producto actualizar(@PathVariable("id") Long id, @Valid @RequestBody Producto entidad) { servicio.obtener(id); entidad.setId(id); return servicio.guardar(entidad); }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable("id") Long id) { servicio.eliminar(id); }
}
