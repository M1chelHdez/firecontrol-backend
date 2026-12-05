package com.firecontrol.usuarios.repositorio;
import org.springframework.data.jpa.repository.JpaRepository;

import com.firecontrol.usuarios.entidad.Usuario;
public interface RepositorioUsuario extends JpaRepository<Usuario, Long> {}
