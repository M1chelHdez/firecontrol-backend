package com.firecontrol.historial.entidad;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
@Entity @Table(name="historial_estados_extintor") @Getter @Setter @NoArgsConstructor
public class HistorialEstadoExtintor {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private Long extintorId;
 @Column(nullable=false) private String estadoAnterior;
 @Column(nullable=false) private String estadoNuevo;
 @Column(nullable=false) private LocalDateTime fechaCambio=LocalDateTime.now();
 private String usuario;
 private String observaciones;
}
