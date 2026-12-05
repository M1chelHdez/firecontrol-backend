package com.firecontrol.extintores.controlador;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.firecontrol.extintores.entidad.Extintor;
import com.firecontrol.extintores.servicio.ServicioExtintor;

import java.util.List;
@RestController
@RequestMapping("/api/v1/extintores")
public class ControladorExtintor {
 private final ServicioExtintor servicio;
 public ControladorExtintor(ServicioExtintor servicio) { this.servicio = servicio; }
 @GetMapping public List<Extintor> listar() { return servicio.listar(); }
 @GetMapping("/{id}") public Extintor obtener(@PathVariable("id") Long id) { return servicio.obtener(id); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Extintor crear(@Valid @RequestBody Extintor entidad) { entidad.setId(null); return servicio.guardar(entidad); }
 @PutMapping("/{id}") public Extintor actualizar(@PathVariable("id") Long id, @Valid @RequestBody Extintor entidad) { servicio.obtener(id); entidad.setId(id); return servicio.guardar(entidad); }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void eliminar(@PathVariable("id") Long id) { servicio.eliminar(id); }
}
