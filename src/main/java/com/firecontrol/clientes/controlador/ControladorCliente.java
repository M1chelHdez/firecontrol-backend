package com.firecontrol.clientes.controlador;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.firecontrol.clientes.entidad.Cliente;
import com.firecontrol.clientes.servicio.ServicioCliente;

import java.util.List;
@RestController
@RequestMapping("/api/v1/clientes")
public class ControladorCliente {
 private final ServicioCliente servicio;
 public ControladorCliente(ServicioCliente servicio) { this.servicio = servicio; }
 @GetMapping public List<Cliente> listar() { return servicio.listar(); }
 @GetMapping("/{id}") public Cliente obtener(@PathVariable("id") Long id) { return servicio.obtener(id); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Cliente crear(@Valid @RequestBody Cliente entidad) { entidad.setId(null); return servicio.guardar(entidad); }
 @PutMapping("/{id}") public Cliente actualizar(@PathVariable("id") Long id, @Valid @RequestBody Cliente entidad) { servicio.obtener(id); entidad.setId(id); return servicio.guardar(entidad); }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable("id") Long id) { servicio.eliminar(id); }
}
