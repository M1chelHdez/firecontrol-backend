package com.firecontrol.reportes;
import java.time.LocalDate;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.firecontrol.extintores.repositorio.RepositorioExtintor;
import com.firecontrol.productos.repositorio.RepositorioProducto;
@RestController @RequestMapping("/api/v1/reportes")
public class ControladorReportes {
 private final RepositorioExtintor extintores; private final RepositorioProducto productos;
 public ControladorReportes(RepositorioExtintor e, RepositorioProducto p){extintores=e;productos=p;}
 @GetMapping("/vencimientos") public Map<String,Object> vencimientos(){
  return Map.of("fechaConsulta",LocalDate.now(),"extintores",extintores.findAll().stream()
   .filter(e->e.getProximaRecarga()!=null && !e.getProximaRecarga().isAfter(LocalDate.now())).toList());
 }
 @GetMapping("/stock-bajo") public Map<String,Object> stockBajo(){
  return Map.of("productos",productos.findAll().stream().filter(p->p.getStockActual()!=null && p.getStockMinimo()!=null && p.getStockActual().compareTo(p.getStockMinimo())<=0).toList());
 }
}
