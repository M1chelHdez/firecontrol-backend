package com.firecontrol.historial.controlador;
import com.firecontrol.historial.entidad.HistorialEstadoExtintor;
import com.firecontrol.historial.repositorio.RepositorioHistorialEstadoExtintor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/historial-extintores")
public class ControladorHistorialExtintor {
 private final RepositorioHistorialEstadoExtintor repositorio;
 public ControladorHistorialExtintor(RepositorioHistorialEstadoExtintor r){repositorio=r;}
 @GetMapping("/{extintorId}") public List<HistorialEstadoExtintor> porExtintor(@PathVariable Long extintorId){return repositorio.findByExtintorIdOrderByFechaCambioDesc(extintorId);}
 @PostMapping public HistorialEstadoExtintor registrar(@RequestBody HistorialEstadoExtintor h){h.setId(null);return repositorio.save(h);}
}
