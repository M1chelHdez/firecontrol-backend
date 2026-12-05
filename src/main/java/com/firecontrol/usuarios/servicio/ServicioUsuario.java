package com.firecontrol.usuarios.servicio;
import java.util.List;

import org.springframework.stereotype.Service;

import com.firecontrol.compartido.RecursoNoEncontradoException;
import com.firecontrol.usuarios.entidad.Usuario;
import com.firecontrol.usuarios.repositorio.RepositorioUsuario;
@Service
public class ServicioUsuario {
 private final RepositorioUsuario repositorio;
 public ServicioUsuario(RepositorioUsuario repositorio) { this.repositorio = repositorio; }
 public List<Usuario> listar() { return repositorio.findAll(); }
 public Usuario obtener(Long id) { return repositorio.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado con id: " + id)); }
 public Usuario guardar(Usuario entidad) { return repositorio.save(entidad); }
 public void eliminar(Long id) { Usuario actual = obtener(id); repositorio.delete(actual); }
}
