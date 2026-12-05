package com.firecontrol.mantenimientos.servicio;
import java.util.List;

import org.springframework.stereotype.Service;

import com.firecontrol.compartido.RecursoNoEncontradoException;
import com.firecontrol.mantenimientos.entidad.Mantenimiento;
import com.firecontrol.mantenimientos.repositorio.RepositorioMantenimiento;
@Service
public class ServicioMantenimiento {
 private final RepositorioMantenimiento repositorio;
 public ServicioMantenimiento(RepositorioMantenimiento repositorio) { this.repositorio = repositorio; }
 public List<Mantenimiento> listar() { return repositorio.findAll(); }
 public Mantenimiento obtener(Long id) { return repositorio.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Mantenimiento no encontrado con id: " + id)); }
 public Mantenimiento guardar(Mantenimiento entidad) { return repositorio.save(entidad); }
 public void eliminar(Long id) { Mantenimiento actual = obtener(id); repositorio.delete(actual); }
}
