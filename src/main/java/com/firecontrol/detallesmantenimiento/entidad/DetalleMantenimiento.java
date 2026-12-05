package com.firecontrol.detallesmantenimiento.entidad;
    import jakarta.persistence.*;
import lombok.*;
    @Entity @Table(name="detallesmantenimiento")
    @Getter @Setter @NoArgsConstructor
    public class DetalleMantenimiento {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
      @Column(nullable=false) private Long mantenimientoId;
  @Column(nullable=false) private Long extintorId;
  private String diagnostico;
  private String trabajoRealizado;
  private String resultado;
  private String observaciones;
    }
