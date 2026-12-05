package com.firecontrol.areas.entidad;
    import jakarta.persistence.*;
import lombok.*;
    @Entity @Table(name="areas")
    @Getter @Setter @NoArgsConstructor
    public class Area {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
      @Column(nullable=false) private Long sucursalId;
  @Column(nullable=false) private String nombre;
  private String descripcion;
  private Boolean activo;
    }
