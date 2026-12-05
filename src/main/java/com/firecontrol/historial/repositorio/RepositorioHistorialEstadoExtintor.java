package com.firecontrol.historial.repositorio;
import com.firecontrol.historial.entidad.HistorialEstadoExtintor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface RepositorioHistorialEstadoExtintor extends JpaRepository<HistorialEstadoExtintor,Long> { List<HistorialEstadoExtintor> findByExtintorIdOrderByFechaCambioDesc(Long extintorId); }
