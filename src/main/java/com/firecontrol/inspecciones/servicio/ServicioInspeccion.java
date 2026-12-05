package com.firecontrol.inspecciones.servicio;
import java.util.List;

import org.springframework.stereotype.Service;

import com.firecontrol.compartido.RecursoNoEncontradoException;
import com.firecontrol.inspecciones.entidad.Inspeccion;
import com.firecontrol.inspecciones.repositorio.RepositorioInspeccion;
@Service
public class ServicioInspeccion {
 private final RepositorioInspeccion repositorio;
 public ServicioInspeccion(RepositorioInspeccion repositorio) { this.repositorio = repositorio; }
 public List<Inspeccion> listar() { return repositorio.findAll(); }
 public Inspeccion obtener(Long id) { return repositorio.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Inspeccion no encontrado con id: " + id)); }
 public Inspeccion guardar(Inspeccion entidad) { return repositorio.save(entidad); }
 public void eliminar(Long id) { Inspeccion actual = obtener(id); repositorio.delete(actual); }
}
