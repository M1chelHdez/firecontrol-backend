package com.firecontrol.extintores.servicio;
import com.firecontrol.compartido.RecursoNoEncontradoException;
import com.firecontrol.extintores.entidad.Extintor;
import com.firecontrol.extintores.repositorio.RepositorioExtintor;

import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ServicioExtintor {
 private final RepositorioExtintor repositorio;
 public ServicioExtintor(RepositorioExtintor repositorio) { this.repositorio = repositorio; }
 public List<Extintor> listar() { return repositorio.findAll(); }
 public Extintor obtener(Long id) { return repositorio.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Extintor no encontrado con id: " + id)); }
 public Extintor guardar(Extintor entidad) { return repositorio.save(entidad); }
 public void eliminar(Long id) { Extintor actual = obtener(id); repositorio.delete(actual); }
}
