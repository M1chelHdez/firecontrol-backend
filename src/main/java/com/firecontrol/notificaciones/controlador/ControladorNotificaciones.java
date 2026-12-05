package com.firecontrol.notificaciones.controlador;
import com.firecontrol.notificaciones.entidad.Notificacion;
import com.firecontrol.notificaciones.repositorio.RepositorioNotificacion;
import com.firecontrol.compartido.RecursoNoEncontradoException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/notificaciones")
public class ControladorNotificaciones {
 private final RepositorioNotificacion repositorio;
 public ControladorNotificaciones(RepositorioNotificacion r){repositorio=r;}
 @GetMapping public List<Notificacion> listar(){return repositorio.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Notificacion crear(@RequestBody Notificacion n){n.setId(null);return repositorio.save(n);}
 @PatchMapping("/{id}/leida") public Notificacion marcarLeida(@PathVariable("id") Long id){Notificacion n=repositorio.findById(id).orElseThrow(()->new RecursoNoEncontradoException("Notificación no encontrada con id: " + id));n.setLeida(true);return repositorio.save(n);}
}
