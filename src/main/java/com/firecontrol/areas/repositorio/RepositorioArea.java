package com.firecontrol.areas.repositorio;
import org.springframework.data.jpa.repository.JpaRepository;

import com.firecontrol.areas.entidad.Area;
public interface RepositorioArea extends JpaRepository<Area, Long> {}
