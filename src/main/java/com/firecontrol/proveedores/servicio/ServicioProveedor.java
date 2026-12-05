package com.firecontrol.proveedores.servicio;
import java.util.List;

import org.springframework.stereotype.Service;

import com.firecontrol.compartido.RecursoNoEncontradoException;
import com.firecontrol.proveedores.entidad.Proveedor;
import com.firecontrol.proveedores.repositorio.RepositorioProveedor;
@Service
public class ServicioProveedor {
 private final RepositorioProveedor repositorio;
 public ServicioProveedor(RepositorioProveedor repositorio) { this.repositorio = repositorio; }
 public List<Proveedor> listar() { return repositorio.findAll(); }
 public Proveedor obtener(Long id) { return repositorio.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Proveedor no encontrado con id: " + id)); }
 public Proveedor guardar(Proveedor entidad) { return repositorio.save(entidad); }
 public void eliminar(Long id) { Proveedor actual = obtener(id); repositorio.delete(actual); }
}
