package com.firecontrol.clientes.repositorio;
import org.springframework.data.jpa.repository.JpaRepository;

import com.firecontrol.clientes.entidad.Cliente;
public interface RepositorioCliente extends JpaRepository<Cliente, Long> {}
