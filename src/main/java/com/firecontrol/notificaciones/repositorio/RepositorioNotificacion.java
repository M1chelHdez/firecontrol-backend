package com.firecontrol.notificaciones.repositorio;
import com.firecontrol.notificaciones.entidad.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RepositorioNotificacion extends JpaRepository<Notificacion,Long> {}
