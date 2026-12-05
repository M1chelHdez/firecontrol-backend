package com.firecontrol.movimientos.repositorio;
import org.springframework.data.jpa.repository.JpaRepository;

import com.firecontrol.movimientos.entidad.MovimientoInventario;
public interface RepositorioMovimientoInventario extends JpaRepository<MovimientoInventario, Long> {}
