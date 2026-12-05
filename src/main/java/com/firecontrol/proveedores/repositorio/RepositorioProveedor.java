package com.firecontrol.proveedores.repositorio;
import org.springframework.data.jpa.repository.JpaRepository;

import com.firecontrol.proveedores.entidad.Proveedor;
public interface RepositorioProveedor extends JpaRepository<Proveedor, Long> {}
