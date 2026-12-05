package com.firecontrol.productos.repositorio;
import org.springframework.data.jpa.repository.JpaRepository;

import com.firecontrol.productos.entidad.Producto;
public interface RepositorioProducto extends JpaRepository<Producto, Long> {}
