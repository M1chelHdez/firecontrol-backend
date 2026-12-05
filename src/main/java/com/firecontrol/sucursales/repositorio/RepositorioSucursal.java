package com.firecontrol.sucursales.repositorio;
import org.springframework.data.jpa.repository.JpaRepository;

import com.firecontrol.sucursales.entidad.Sucursal;
public interface RepositorioSucursal extends JpaRepository<Sucursal, Long> {}
