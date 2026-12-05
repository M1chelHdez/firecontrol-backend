package com.firecontrol.areas.servicio;
import com.firecontrol.areas.entidad.Area;
import com.firecontrol.areas.repositorio.RepositorioArea;
import com.firecontrol.compartido.RecursoNoEncontradoException;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ServicioArea {
 private final RepositorioArea repositorio;
 public ServicioArea(RepositorioArea repositorio) { this.repositorio = repositorio; }
 public List<Area> listar() { return repositorio.findAll(); }
 public Area obtener(Long id) { return repositorio.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Area no encontrado con id: " + id)); }
 public Area guardar(Area entidad) { return repositorio.save(entidad); }
 public void eliminar(Long id) { Area actual = obtener(id); repositorio.delete(actual); }
}
