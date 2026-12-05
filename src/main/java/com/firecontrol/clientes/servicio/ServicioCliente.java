package com.firecontrol.clientes.servicio;
import com.firecontrol.clientes.entidad.Cliente;
import com.firecontrol.clientes.repositorio.RepositorioCliente;
import com.firecontrol.compartido.RecursoNoEncontradoException;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ServicioCliente {
 private final RepositorioCliente repositorio;
 public ServicioCliente(RepositorioCliente repositorio) { this.repositorio = repositorio; }
 public List<Cliente> listar() { return repositorio.findAll(); }
 public Cliente obtener(Long id) { return repositorio.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado con id: " + id)); }
 public Cliente guardar(Cliente entidad) { return repositorio.save(entidad); }
 public void eliminar(Long id) { Cliente actual = obtener(id); repositorio.delete(actual); }
}
