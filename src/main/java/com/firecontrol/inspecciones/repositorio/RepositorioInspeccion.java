package com.firecontrol.inspecciones.repositorio;
import org.springframework.data.jpa.repository.JpaRepository;

import com.firecontrol.inspecciones.entidad.Inspeccion;
public interface RepositorioInspeccion extends JpaRepository<Inspeccion, Long> {}
