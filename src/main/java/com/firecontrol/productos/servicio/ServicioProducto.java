package com.firecontrol.productos.servicio;
import java.util.List;

import org.springframework.stereotype.Service;

import com.firecontrol.compartido.RecursoNoEncontradoException;
import com.firecontrol.productos.entidad.Producto;
import com.firecontrol.productos.repositorio.RepositorioProducto;
@Service
public class ServicioProducto {
 private final RepositorioProducto repositorio;
 public ServicioProducto(RepositorioProducto repositorio) { this.repositorio = repositorio; }
 public List<Producto> listar() { return repositorio.findAll(); }
 public Producto obtener(Long id) { return repositorio.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado con id: " + id)); }
 public Producto guardar(Producto entidad) { return repositorio.save(entidad); }
 public void eliminar(Long id) { Producto actual = obtener(id); repositorio.delete(actual); }
}
