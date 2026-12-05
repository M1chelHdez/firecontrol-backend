package com.firecontrol.sucursales.servicio;
import java.util.List;

import org.springframework.stereotype.Service;

import com.firecontrol.compartido.RecursoNoEncontradoException;
import com.firecontrol.sucursales.entidad.Sucursal;
import com.firecontrol.sucursales.repositorio.RepositorioSucursal;
@Service
public class ServicioSucursal {
 private final RepositorioSucursal repositorio;
 public ServicioSucursal(RepositorioSucursal repositorio) { this.repositorio = repositorio; }
 public List<Sucursal> listar() { return repositorio.findAll(); }
 public Sucursal obtener(Long id) { return repositorio.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Sucursal no encontrado con id: " + id)); }
 public Sucursal guardar(Sucursal entidad) { return repositorio.save(entidad); }
 public void eliminar(Long id) { Sucursal actual = obtener(id); repositorio.delete(actual); }
}
