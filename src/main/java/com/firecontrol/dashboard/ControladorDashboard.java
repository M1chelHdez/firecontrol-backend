package com.firecontrol.dashboard;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.firecontrol.extintores.repositorio.RepositorioExtintor;
import com.firecontrol.inspecciones.repositorio.RepositorioInspeccion;
import com.firecontrol.mantenimientos.repositorio.RepositorioMantenimiento;
import com.firecontrol.productos.repositorio.RepositorioProducto;
@RestController @RequestMapping("/api/v1/dashboard")
public class ControladorDashboard {
 private final RepositorioExtintor extintores; private final RepositorioInspeccion inspecciones;
 private final RepositorioMantenimiento mantenimientos; private final RepositorioProducto productos;
 public ControladorDashboard(RepositorioExtintor e, RepositorioInspeccion i, RepositorioMantenimiento m, RepositorioProducto p){extintores=e;inspecciones=i;mantenimientos=m;productos=p;}
 @GetMapping public Map<String,Long> resumen(){
  return Map.of("extintoresTotales",extintores.count(),"inspeccionesRegistradas",inspecciones.count(),
   "mantenimientosRegistrados",mantenimientos.count(),"productosRegistrados",productos.count());
 }
}
