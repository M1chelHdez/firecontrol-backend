package com.firecontrol.detallesmantenimiento.servicio;
import com.firecontrol.compartido.RecursoNoEncontradoException;
import com.firecontrol.detallesmantenimiento.entidad.DetalleMantenimiento;
import com.firecontrol.detallesmantenimiento.repositorio.RepositorioDetalleMantenimiento;

import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ServicioDetalleMantenimiento {
 private final RepositorioDetalleMantenimiento repositorio;
 public ServicioDetalleMantenimiento(RepositorioDetalleMantenimiento repositorio) { this.repositorio = repositorio; }
 public List<DetalleMantenimiento> listar() { return repositorio.findAll(); }
 public DetalleMantenimiento obtener(Long id) { return repositorio.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("DetalleMantenimiento no encontrado con id: " + id)); }
 public DetalleMantenimiento guardar(DetalleMantenimiento entidad) { return repositorio.save(entidad); }
 public void eliminar(Long id) { DetalleMantenimiento actual = obtener(id); repositorio.delete(actual); }
}
