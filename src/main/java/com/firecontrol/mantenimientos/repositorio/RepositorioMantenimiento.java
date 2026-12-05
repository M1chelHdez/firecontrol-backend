package com.firecontrol.mantenimientos.repositorio;
import org.springframework.data.jpa.repository.JpaRepository;

import com.firecontrol.mantenimientos.entidad.Mantenimiento;
public interface RepositorioMantenimiento extends JpaRepository<Mantenimiento, Long> {}
