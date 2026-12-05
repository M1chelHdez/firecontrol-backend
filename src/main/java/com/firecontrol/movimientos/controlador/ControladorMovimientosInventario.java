package com.firecontrol.movimientos.controlador;
import com.firecontrol.movimientos.entidad.MovimientoInventario;
import com.firecontrol.movimientos.servicio.ServicioMovimientoInventario;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/movimientos-inventario")
public class ControladorMovimientosInventario {
 private final ServicioMovimientoInventario servicio;
 public ControladorMovimientosInventario(ServicioMovimientoInventario servicio){this.servicio=servicio;}
 @GetMapping public List<MovimientoInventario> listar(){return servicio.listar();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public MovimientoInventario registrar(@RequestBody MovimientoInventario m){m.setId(null);return servicio.registrar(m);}
}
