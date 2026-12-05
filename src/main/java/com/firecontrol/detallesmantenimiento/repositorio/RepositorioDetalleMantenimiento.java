package com.firecontrol.detallesmantenimiento.repositorio;
import org.springframework.data.jpa.repository.JpaRepository;

import com.firecontrol.detallesmantenimiento.entidad.DetalleMantenimiento;
public interface RepositorioDetalleMantenimiento extends JpaRepository<DetalleMantenimiento, Long> {}
