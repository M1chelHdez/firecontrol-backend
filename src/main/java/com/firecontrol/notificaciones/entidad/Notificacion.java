package com.firecontrol.notificaciones.entidad;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
@Entity @Table(name="notificaciones") @Getter @Setter @NoArgsConstructor
public class Notificacion {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String titulo;
 @Column(nullable=false, length=1000) private String mensaje;
 @Column(nullable=false) private String tipo;
 private Long referenciaId;
 @Column(nullable=false) private Boolean leida=false;
 @Column(nullable=false) private LocalDateTime fechaCreacion=LocalDateTime.now();
}
